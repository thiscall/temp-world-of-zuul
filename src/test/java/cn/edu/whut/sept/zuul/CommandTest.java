package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CommandTest
{
    @Test
    void knownCommandWithSecondWord()
    {
        Command command = new Command("go", "east");
        assertEquals("go", command.getCommandWord());
        assertEquals("east", command.getSecondWord());
        assertFalse(command.isUnknown());
        assertTrue(command.hasSecondWord());
    }

    @Test
    void commandWithoutSecondWord()
    {
        Command command = new Command("look", null);
        assertEquals("look", command.getCommandWord());
        assertNull(command.getSecondWord());
        assertFalse(command.isUnknown());
        assertFalse(command.hasSecondWord());
    }

    @Test
    void nullCommandWordMeansUnknown()
    {
        Command command = new Command(null, null);
        assertTrue(command.isUnknown());
        assertNull(command.getCommandWord());
        assertFalse(command.hasSecondWord());
    }
}
