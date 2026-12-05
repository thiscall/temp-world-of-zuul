package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandWordsTest
{
    @Test
    void registeredWordCanBeLookedUp()
    {
        CommandWords words = new CommandWords();
        CommandHandler handler = (command, game) -> false;

        words.register("look", handler);

        assertTrue(words.isCommand("look"));
        assertFalse(words.isCommand("fly"));
        assertFalse(words.isCommand(null));
        assertSame(handler, words.getHandler("look"));
        assertNull(words.getHandler("fly"));
    }

    @Test
    void registeringSameWordAgainReplacesHandler()
    {
        CommandWords words = new CommandWords();
        CommandHandler first = (command, game) -> false;
        CommandHandler second = (command, game) -> true;

        words.register("quit", first);
        words.register("quit", second);

        assertSame(second, words.getHandler("quit"));
    }

    @Test
    void showAllPrintsWordsInRegistrationOrder()
    {
        CommandWords words = new CommandWords();
        words.register("go", (command, game) -> false);
        words.register("quit", (command, game) -> false);

        assertEquals("go  quit  " + System.lineSeparator(), TestOutput.capture(words::showAll));
    }
}
