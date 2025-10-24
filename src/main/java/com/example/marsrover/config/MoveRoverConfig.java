package com.example.marsrover.config;

import com.example.marsrover.domain.Directions;
import com.example.marsrover.domain.MoveRoverServiceImpl;
import com.example.marsrover.domain.Rover;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MoveRoverConfig {

    @Bean
    public MoveRoverServiceImpl moveRoverService(Rover rover) {
        return new MoveRoverServiceImpl(rover);
    }

    @Bean
    public Rover rover() {
        return new Rover(0, 0, Directions.N);
    }

}
