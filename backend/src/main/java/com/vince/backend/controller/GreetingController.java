package com.vince.backend.controller;
import com.vince.backend.dto.GreetingResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


// GreetingController: Takes incoming web requests for greetings and returns a formatted JSON response.
// NameController: Takes incoming web requests for a specific name ID and passes that request down to the service layer.
// GreetingResponse: Takes raw text and shapes it into a standardized data transfer object (DTO) so it looks clean when sent over the web.
// NameEntry: Takes data attributes, like an ID and a string, and maps them directly into a database table structure.
// NameRepository: Takes data access requests from the service and handles the actual background SQL commands to retrieve or save database records.
// NameService: Takes a request from the controller, applies business rules to check if the data exists in the repository, and either returns the data or throws a 404 error.
// BackendApplication: Takes all of your configured components and launches the Spring Boot server so the entire application can run.

// Listen for basic web requests and sends back a simple response
@RestController
public class GreetingController {

    @GetMapping("/api/hello")
    public GreetingResponse hello(@RequestParam(defaultValue = "Vincent") String name){
        return new GreetingResponse("Hello, " + name);
    }

}
