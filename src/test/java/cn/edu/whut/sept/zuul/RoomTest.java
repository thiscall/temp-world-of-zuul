package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RoomTest
{
    @Test
    void exitsAreStoredByDirection()
    {
        Room outside = new Room("outside");
        Room theater = new Room("in a lecture theater");
        outside.setExit("east", theater);
        assertSame(theater, outside.getExit("east"));
        assertNull(outside.getExit("west"));
    }

    @Test
    void itemsCanBeAddedFoundAndRemoved()
    {
        Room room = new Room("in a computing lab");
        assertTrue(room.getItems().isEmpty());
        assertNull(room.getItem("laptop"));

        Item laptop = new Item("laptop", "a laptop computer", 5);
        room.addItem(laptop);
        assertEquals(1, room.getItems().size());
        assertSame(laptop, room.getItem("laptop"));

        assertSame(laptop, room.removeItem("laptop"));
        assertNull(room.removeItem("laptop"));
        assertTrue(room.getItems().isEmpty());
    }

    @Test
    void totalWeightSumsAllItems()
    {
        Room room = new Room("in the campus pub");
        room.addItem(new Item("mug", "a beer mug", 3));
        room.addItem(new Item("key", "a key to the office", 1));
        assertEquals(4, room.getTotalWeight());
    }

    @Test
    void longDescriptionShowsExitsAndItems()
    {
        Room outside = new Room("outside");
        outside.setExit("east", new Room("in a lecture theater"));
        outside.addItem(new Item("book", "a book", 2));

        String description = outside.getLongDescription();
        assertTrue(description.startsWith("You are outside."));
        assertTrue(description.contains("Exits: east"));
        assertTrue(description.contains("book (weight: 2)"));
    }

    @Test
    void longDescriptionWithoutItemsSaysNone()
    {
        assertTrue(new Room("pub").getLongDescription().contains("Items: none"));
    }

    @Test
    void itemListIsUnmodifiable()
    {
        Room room = new Room("pub");
        assertThrows(UnsupportedOperationException.class, () -> room.getItems().add(new Item("x", "x", 1)));
    }
}
