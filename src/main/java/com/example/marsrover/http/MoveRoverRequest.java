package com.example.marsrover.http;

import java.util.List;

public record MoveRoverRequest(List<Character> commands) {
}
