package com.vince.backend.service;

import com.vince.backend.model.NameEntry;
import com.vince.backend.repository.NameRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


// Takes a request from the controller, applies business rule to check if the data exists in the repository and either returns data or throws a 404 error

// 1. Create a `NameService` class that receives the repository via constructor injection. Implement a method to find a name by ID that returns a proper error response (or throws a handled exception) when the record is not found.
// 2. Update the controller to use the service. Seed one initial record on startup (using `CommandLineRunner` or `data.sql`).
//3. Add service unit tests (mocking the repository) and integration tests. Include a test that verifies the not-found case returns an appropriate error response.

@Service
public class NameService {
    private final NameRepository repository;

    public NameService(NameRepository repository) {
        this.repository = repository;
    }

    public NameEntry getNameById(Long id){
        // Create exception if the database search comes up empty.
        return repository.findById(id).orElseThrow(()  -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Name not found"));
    }
}
