package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandHandlerTest
{
    private Game game;

    @BeforeEach
    void createGame()
    {
        game = new Game();
    }

    private String execute(CommandHandler handler, String word, String secondWord)
    {
        return TestOutput.capture(() -> handler.execute(new Command(word, secondWord), game));
    }

    @Test
    void goMovesToNeighbourRoom()
    {
        Room outside = game.getCurrentRoom();
        Room theater = outside.getExit("east");

        String output = execute(new GoCommand(), "go", "east");
        assertSame(theater, game.getCurrentRoom());
        assertTrue(output.contains("You are in a lecture theater."));
    }

    @Test
    void goWithoutDirectionOrWithWrongDirectionStaysInRoom()
    {
        Room outside = game.getCurrentRoom();

        assertTrue(execute(new GoCommand(), "go", null).contains("Go where?"));
        assertTrue(execute(new GoCommand(), "go", "up").contains("There is no door!"));
        assertSame(outside, game.getCurrentRoom());
    }

    @Test
    void backReturnsToPreviousRoom()
    {
        Room outside = game.getCurrentRoom();
        Room theater = outside.getExit("east");
        game.goToRoom(theater);

        execute(new BackCommand(), "back", null);
        assertSame(outside, game.getCurrentRoom());
        assertTrue(execute(new BackCommand(), "back", null).contains("already at the beginning"));
    }

    @Test
    void backRejectsSecondWord()
    {
        assertTrue(execute(new BackCommand(), "back", "home").contains("Back what?"));
    }

    @Test
    void quitReturnsTrueOnlyWithoutSecondWord()
    {
        assertTrue(new QuitCommand().execute(new Command("quit", null), game));
        assertTrue(execute(new QuitCommand(), "quit", "now").contains("Quit what?"));
        assertTrue(!new QuitCommand().execute(new Command("quit", "now"), game));
    }

    @Test
    void takeMovesItemFromRoomToPlayer()
    {
        Room theater = game.getCurrentRoom().getExit("east");
        game.goToRoom(theater);
        Item book = theater.getItem("book");

        String output = execute(new TakeCommand(), "take", "book");
        assertTrue(output.contains("You take the book."));
        assertNull(theater.getItem("book"));
        assertEquals(1, game.getPlayer().getItems().size());
        assertSame(book, game.getPlayer().getItems().get(0));
    }

    @Test
    void takeRejectsMissingItemAndMissingArgument()
    {
        assertTrue(execute(new TakeCommand(), "take", null).contains("Take what?"));
        assertTrue(execute(new TakeCommand(), "take", "laptop").contains("There is no laptop here."));
    }

    @Test
    void takeRejectsItemOverWeightLimit()
    {
        game.getCurrentRoom().addItem(new Item("anvil", "a heavy anvil", 100));

        String output = execute(new TakeCommand(), "take", "anvil");
        assertTrue(output.contains("You cannot carry that much weight."));
        assertNull(game.getPlayer().removeItem("anvil"));
        assertEquals(100, game.getCurrentRoom().getItem("anvil").getWeight());
    }

    @Test
    void dropMovesItemBackToRoom()
    {
        game.getPlayer().addItem(new Item("book", "a book", 2));

        String output = execute(new DropCommand(), "drop", "book");
        assertTrue(output.contains("You drop the book."));
        assertTrue(game.getPlayer().getItems().isEmpty());
        assertEquals(2, game.getCurrentRoom().getItem("book").getWeight());
    }

    @Test
    void dropRejectsMissingArgumentAndUncarriedItem()
    {
        assertTrue(execute(new DropCommand(), "drop", null).contains("Drop what?"));
        assertTrue(execute(new DropCommand(), "drop", "book").contains("You are not carrying book."));
    }

    @Test
    void dropAllEmptiesInventory()
    {
        game.getPlayer().addItem(new Item("book", "a book", 2));
        game.getPlayer().addItem(new Item("mug", "a mug", 3));

        String output = execute(new DropCommand(), "drop", "all");
        assertTrue(output.contains("You drop all your items."));
        assertTrue(game.getPlayer().getItems().isEmpty());
        assertEquals(2, game.getCurrentRoom().getItem("book").getWeight());
        assertEquals(3, game.getCurrentRoom().getItem("mug").getWeight());
    }

    @Test
    void dropAllWithEmptyInventoryWarnsPlayer()
    {
        assertTrue(execute(new DropCommand(), "drop", "all").contains("You are not carrying anything."));
    }

    @Test
    void itemsPrintsRoomAndInventoryTotals()
    {
        game.getPlayer().addItem(new Item("book", "a book", 2));

        String output = execute(new ItemsCommand(), "items", null);
        assertTrue(output.contains("Items in the room:"));
        assertTrue(output.contains("Items carried by"));
        assertTrue(output.contains("Total weight: 2 (max: 10)"));
        assertTrue(output.contains("book (weight: 2)"));
    }

    @Test
    void lookPrintsCurrentRoom()
    {
        assertTrue(execute(new LookCommand(), "look", null).contains("You are outside the main entrance"));
    }

    @Test
    void helpListsAllCommandWords()
    {
        String output = execute(new HelpCommand(), "help", null);
        assertTrue(output.contains("Your command words are:"));
        for (String word : new String[] {"go", "quit", "help", "look", "back", "take", "drop", "items", "eat"}) {
            assertTrue(output.contains(word));
        }
    }

    @Test
    void eatIncreasesMaxWeightWithCookieInRoom()
    {
        game.getCurrentRoom().removeItem("cookie");
        game.getCurrentRoom().addItem(new MagicCookie(1, 10));

        String output = execute(new EatCommand(), "eat", "cookie");
        assertTrue(output.contains("increases by 10"));
        assertEquals(20, game.getPlayer().getMaxWeight());
        assertNull(game.getCurrentRoom().getItem("cookie"));
    }

    @Test
    void eatConsumesCookieFromInventoryFirst()
    {
        game.getPlayer().addItem(new MagicCookie(1, 5));

        execute(new EatCommand(), "eat", "cookie");
        assertEquals(15, game.getPlayer().getMaxWeight());
        assertTrue(game.getPlayer().getItems().isEmpty());
    }

    @Test
    void eatWithoutCookieOrWithWrongArgumentFails()
    {
        game.getCurrentRoom().removeItem("cookie");

        assertTrue(execute(new EatCommand(), "eat", null).contains("Eat what?"));
        assertTrue(execute(new EatCommand(), "eat", "book").contains("You cannot eat that."));
        assertTrue(execute(new EatCommand(), "eat", "cookie").contains("There is no magic cookie here."));
        assertEquals(10, game.getPlayer().getMaxWeight());
    }
}
