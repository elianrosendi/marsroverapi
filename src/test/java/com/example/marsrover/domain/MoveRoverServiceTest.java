package com.example.marsrover.domain;

import com.example.marsrover.http.MoveRoverResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class MoveRoverServiceTest {

    private Rover rover;
    private MoveRoverService toTest;
    private List<Character> commands;

    @BeforeEach
    void setUp() {
        int x = 0;
        int y = 0;

        Directions directions = Directions.N;

        this.rover = new Rover(x, y, directions);
        this.toTest = new MoveRoverServiceImpl(rover);
        this.commands = new ArrayList<>();
    }

    @Test
    void testCommandRoverMoveForward() {

        this.commands.add('f');

        MoveRoverResponse response = toTest.moveRover(commands);

        Assertions.assertEquals(0, response.positionX());
        Assertions.assertEquals(1, response.positionY());
        Assertions.assertEquals(Directions.N, response.facingDirections());
    }

    @Test
    void testCommandRoverMoveBackwards() {
        this.commands.add('b');

        MoveRoverResponse response = toTest.moveRover(commands);

        Assertions.assertEquals(0, response.positionX());
        Assertions.assertEquals(-1, response.positionY());
        Assertions.assertEquals(Directions.N, response.facingDirections());
    }

    @Test
    void testCommandRoverTurnLeft() {
        this.commands.add('l');
        this.commands.add('l');

        MoveRoverResponse response = toTest.moveRover(commands);

        Assertions.assertEquals(0, response.positionX());
        Assertions.assertEquals(0, response.positionY());
        Assertions.assertEquals(Directions.S, response.facingDirections());
    }

    @Test
    void testCommandRoverTurnRight() {
        this.commands.add('r');
        this.commands.add('r');
        this.commands.add('r');

        MoveRoverResponse response = toTest.moveRover(commands);

        Assertions.assertEquals(0, response.positionX());
        Assertions.assertEquals(0, response.positionY());
        Assertions.assertEquals(Directions.W, response.facingDirections());
    }

    @Test
    void testCommandRoverMoveAround() {

        this.commands.add('r');
        this.commands.add('f');
        this.commands.add('f');
        this.commands.add('l');
        this.commands.add('f');
        this.commands.add('f');

        MoveRoverResponse response = toTest.moveRover(commands);

        Assertions.assertEquals(2, response.positionX());
        Assertions.assertEquals(2, response.positionY());
        Assertions.assertEquals(Directions.N, response.facingDirections());
    }
}
