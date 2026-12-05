package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameTest
{
    @Test
    void startsOutsideWithPlayerAndExits()
    {
        Game game = new Game();

        assertEquals("outside the main entrance of the university",
                game.getCurrentRoom().getShortDescription());
        assertSame(game.getCurrentRoom(), game.getPlayer().getCurrentRoom());
        assertEquals(10, game.getPlayer().getMaxWeight());
        assertNotNull(game.getCurrentRoom().getExit("east"));
        assertNotNull(game.getCurrentRoom().getExit("south"));
        assertNotNull(game.getCurrentRoom().getExit("west"));
        assertNotNull(game.getPlayer().getName());
    }

    @Test
    void roomsAreConnectedInBothDirections()
    {
        Game game = new Game();

        Room outside = game.getCurrentRoom();
        Room theater = outside.getExit("east");
        assertSame(outside, theater.getExit("west"));

        Room pub = outside.getExit("west");
        assertSame(outside, pub.getExit("east"));
        assertTrue(pub.getExit("north") instanceof TransportRoom);

        Room lab = outside.getExit("south");
        assertSame(outside, lab.getExit("north"));
        assertEquals("in the computing admin office", lab.getExit("east").getShortDescription());
    }

    @Test
    void goToRoomRecordsHistoryForBack()
    {
        Game game = new Game();
        Room outside = game.getCurrentRoom();
        Room theater = outside.getExit("east");

        game.goToRoom(theater);
        assertSame(theater, game.getCurrentRoom());

        game.goToRoom(outside);
        assertSame(outside, game.getCurrentRoom());

        assertTrue(game.goBack());
        assertSame(theater, game.getCurrentRoom());

        assertTrue(game.goBack());
        assertSame(outside, game.getCurrentRoom());

        assertFalse(game.goBack());
        assertSame(outside, game.getCurrentRoom());
    }

    @Test
    void enteringTransportRoomTeleportsPlayerAway()
    {
        Game game = new Game();
        game.goToRoom(game.getCurrentRoom().getExit("west"));

        Room transport = game.getCurrentRoom().getExit("north");
        assertTrue(transport instanceof TransportRoom);

        game.goToRoom(transport);
        assertNotSame(transport, game.getCurrentRoom());
    }
}
