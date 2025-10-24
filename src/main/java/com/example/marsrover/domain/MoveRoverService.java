package com.example.marsrover.domain;

import com.example.marsrover.http.MoveRoverResponse;

import java.util.List;

public interface MoveRoverService {
    MoveRoverResponse moveRover(List<Character> commands);
}
