package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ItemTest
{
    @Test
    void gettersReturnConstructorValues()
    {
        Item item = new Item("book", "a programming textbook", 2);
        assertEquals("book", item.getName());
        assertEquals("a programming textbook", item.getDescription());
        assertEquals(2, item.getWeight());
    }

    @Test
    void toStringContainsNameWeightAndDescription()
    {
        Item item = new Item("mug", "a beer mug", 3);
        assertEquals("mug (weight: 3) - a beer mug", item.toString());
    }

    @Test
    void magicCookieIsAnItemWithExtraWeight()
    {
        MagicCookie cookie = new MagicCookie(1, 10);
        assertEquals("cookie", cookie.getName());
        assertEquals("a magic cookie", cookie.getDescription());
        assertEquals(1, cookie.getWeight());
        assertEquals(10, cookie.getExtraWeight());
    }
}
