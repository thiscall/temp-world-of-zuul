package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransportRoomTest
{
    @Test
    void withoutDestinationsRoomReturnsItself()
    {
        TransportRoom room = new TransportRoom("in a mysterious transport chamber");
        assertSame(room, room.getRandomDestination(new Random(1)));
    }

    @Test
    void randomDestinationComesFromConfiguredRooms()
    {
        TransportRoom transport = new TransportRoom("in a mysterious transport chamber");
        Room outside = new Room("outside");
        Room theater = new Room("in a lecture theater");
        transport.addDestination(outside);
        transport.addDestination(theater);

        Random random = new Random(2024);
        for (int i = 0; i < 20; i++) {
            Room destination = transport.getRandomDestination(random);
            assertTrue(destination == outside || destination == theater);
        }
    }
}
