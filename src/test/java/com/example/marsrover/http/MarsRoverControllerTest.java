package com.example.marsrover.http;

import com.example.marsrover.domain.Directions;
import com.example.marsrover.domain.MoveRoverService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest
public class MarsRoverControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private MoveRoverService roverService;

    @Test
    public void testMoveRoverEndpoint() throws Exception {
        List<Character> commands = List.of('f', 'd');

        MoveRoverResponse roverResponse = new MoveRoverResponse(1, 0, Directions.N);
        when(roverService.moveRover(commands)).thenReturn(roverResponse);
        mvc.perform(post("/rover/move")
                        .contentType("application/json")
                        .content(
                                """
                                        {"commands":["f","d"]}
                                        """)
                )
                .andExpect(status().isCreated())
                .andExpect(it -> assertEquals(expectedResponse(), it.getResponse().getContentAsString()));

        verify(roverService).moveRover(commands);
    }

    private String expectedResponse() {
        return """
                {"positionX":1,"positionY":0,"facingDirections":"N"}
                """.trim();
    }
}