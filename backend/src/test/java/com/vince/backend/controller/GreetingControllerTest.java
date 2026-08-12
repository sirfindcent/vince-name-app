package com.vince.backend.controller;

import com.vince.backend.repository.NameRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;


//GreetingControllerTest: Takes simulated HTTP requests to the greeting endpoint and verifies that it successfully returns the correct JSON text message.
//NameControllerTest: Takes simulated web requests for specific name IDs and verifies that the controller correctly routes them and returns the proper HTTP status codes (like 200 OK or 404 Not Found).
//NameRepositoryTest: Takes a real, temporary H2 database and verifies that the application can successfully save and pull actual data records using SQL commands.
//NameServiceTest: Takes a fake, mocked database and verifies that the business logic correctly returns data when an ID exists or throws an exception when it is missing.
//BackendApplicationTests: Takes the entire Spring Boot configuration and verifies that the application context can successfully boot up without crashing.

// Takes simulated HTTP requests to the greeting endpoint and verifies that it successfully returns the correct JSON text message.
@WebMvcTest(GreetingController.class)
public class GreetingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean // Ask bean to make fake database
    private NameRepository repository;

    @Test
    public void shouldReturnGreeting() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.greeting").value("Hello, Vincent"));
    }

    @Test
    public void shouldReturnCustomizedGreeting() throws Exception {
        mockMvc.perform(get("/api/hello?name=Deku"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.greeting").value("Hello, Deku"));
    }
}
