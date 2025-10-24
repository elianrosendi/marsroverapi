package com.example.marsrover.domain;

import com.example.marsrover.http.MoveRoverResponse;

import java.util.List;

import static com.example.marsrover.domain.Directions.*;

public record MoveRoverServiceImpl(Rover rover) implements MoveRoverService {

    @Override
    public MoveRoverResponse moveRover(List<Character> commands) {
        for (int command : commands) {
            switch (command){
                case 'f' -> moveForwards();
                case 'b' -> moveBackwards();
                case 'l' -> turnLeft();
                case 'r' -> turnRight();
                default -> throw new RuntimeException("Unsupported command");
            }

        }
        return new MoveRoverResponse(rover.positionX, rover.positionY, rover.facingDirections);
    }

    private void moveForwards() {
        switch (rover.facingDirections) {
            case N -> rover.positionY++;
            case S -> rover.positionY--;
            case E -> rover.positionX++;
            case W -> rover.positionX--;
        }
    }

    private void moveBackwards() {
        switch (rover.facingDirections) {
            case N -> rover.positionY--;
            case S -> rover.positionY++;
            case E -> rover.positionX--;
            case W -> rover.positionX++;
        }
    }

    private void turnLeft() {
        switch (rover.facingDirections) {
            case N -> rover.facingDirections = W;
            case S -> rover.facingDirections = E;
            case E -> rover.facingDirections = N;
            case W -> rover.facingDirections = S;
        }
    }

    private void turnRight() {
        switch (rover.facingDirections) {
            case N -> rover.facingDirections = E;
            case S -> rover.facingDirections = W;
            case E -> rover.facingDirections = S;
            case W -> rover.facingDirections = N;
        }
    }
}
