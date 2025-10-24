package com.example.marsrover.domain;

public class Rover {
    public int positionX;
    public int positionY;
    public Directions facingDirections;

    public Rover(int startingPointX, int startingPointY, Directions facingDirections) {
        this.positionX = startingPointX;
        this.positionY = startingPointY;
        this.facingDirections = facingDirections;
    }
}
