package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PlayerTest
{
    private final Room outside = new Room("outside");
    private final Player player = new Player("alice", outside, 10);

    @Test
    void storesNameRoomAndMaxWeight()
    {
        assertEquals("alice", player.getName());
        assertSame(outside, player.getCurrentRoom());
        assertEquals(10, player.getMaxWeight());
    }

    @Test
    void currentRoomCanBeChanged()
    {
        Room lab = new Room("in a computing lab");
        player.setCurrentRoom(lab);
        assertSame(lab, player.getCurrentRoom());
    }

    @Test
    void canCarryRespectsWeightLimit()
    {
        assertTrue(player.canCarry(new Item("book", "a book", 10)));
        assertFalse(player.canCarry(new Item("laptop", "a laptop", 11)));

        player.addItem(new Item("laptop", "a laptop", 5));
        assertEquals(5, player.getTotalWeight());
        assertTrue(player.canCarry(new Item("book", "a book", 5)));
        assertFalse(player.canCarry(new Item("mug", "a mug", 6)));
    }

    @Test
    void removeItemRemovesOnlyMatchingItem()
    {
        Item book = new Item("book", "a book", 2);
        player.addItem(book);
        player.addItem(new Item("mug", "a mug", 3));

        assertSame(book, player.removeItem("book"));
        assertNull(player.removeItem("book"));
        assertEquals(3, player.getTotalWeight());
    }

    @Test
    void removeAllItemsEmptiesInventory()
    {
        player.addItem(new Item("book", "a book", 2));
        player.addItem(new Item("mug", "a mug", 3));

        List<Item> removed = player.removeAllItems();
        assertEquals(2, removed.size());
        assertTrue(player.getItems().isEmpty());
        assertEquals(0, player.getTotalWeight());
        assertTrue(player.removeAllItems().isEmpty());
    }

    @Test
    void increaseMaxWeightAddsToLimit()
    {
        player.increaseMaxWeight(5);
        assertEquals(15, player.getMaxWeight());
    }

    @Test
    void itemListIsUnmodifiable()
    {
        assertThrows(UnsupportedOperationException.class, () -> player.getItems().add(new Item("x", "x", 1)));
    }
}
