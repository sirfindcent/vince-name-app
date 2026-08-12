package com.vince.backend.service;

import com.vince.backend.model.NameEntry;
import com.vince.backend.repository.NameRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;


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

    // Return all names in a list
    public List<NameEntry> getAllNames(){
        // Call repository.findAll and save it into ArrayList
        List<NameEntry> allNames = repository.findAll();

        // Pass Arraylist into LinkedList to convert it
        LinkedList<NameEntry> nameList = new LinkedList<NameEntry>(allNames);

        // Stream filter the list (filter out any names that are null or too short less than 2)
        LinkedList<NameEntry> filteredList = new LinkedList<>(nameList.stream()
                .filter(n -> n.getName() != null &&  n.getName().length() > 2)
                .toList());

        // Loop through filtered list and add each entry to the HashMap.
        HashMap<Long, NameEntry> mapping = new HashMap<>();

        for(NameEntry name : filteredList){
            mapping.put(name.getId(), name);
        }

        // Return the filtered list to the controller
        return filteredList;
    }
}
