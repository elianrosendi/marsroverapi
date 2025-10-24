package com.example.marsrover.http;

import com.example.marsrover.domain.MoveRoverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rover/move")
@ComponentScan
public class MoveRoverController {

    @Autowired
    MoveRoverService roverService;

    @PostMapping
    public ResponseEntity<MoveRoverResponse> moveRover(@RequestBody MoveRoverRequest commandsRequest) {
        return ResponseEntity
                .status(201)
                .contentType(MediaType.APPLICATION_JSON)
                .body(roverService.moveRover(commandsRequest.commands()));
    }
}
