package com.example.marsrover.http;

import com.example.marsrover.domain.Directions;

public record MoveRoverResponse(Integer positionX, Integer positionY, Directions facingDirections) {
}
