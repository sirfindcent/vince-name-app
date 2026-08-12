package com.vince.backend.service;
import com.vince.backend.model.NameEntry;
import com.vince.backend.repository.NameRepository;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;

// Takes a fake, mocked database and verifies that the business logic correctly returns data when an ID exists or throws an exception when it is missing.
@ExtendWith(MockitoExtension.class) // Turn on mocking tools

public class NameServiceTest {
    @Mock //Declare fake database
    private NameRepository repository; // Declare fake database

    @InjectMocks // Declare the service we're testing
    private NameService service;

    @Test
    public void testGetNameById_Success(){ // Test when id is found

        // 1. Arrange: Create fake data
        NameEntry test = new NameEntry();
        test.setId(1L);
        test.setName("Vincent");

        // Tell fake database to return test when ID 1 is requested
        when(repository.findById(1L)).thenReturn(Optional.of(test));

        // 2. Act: Call the service using the SAME ID
        NameEntry Result = service.getNameById(1L);

        // 3. Assert: Check if the result matches what we expect
        Assertions.assertEquals(test, Result);

    }
    @Test
    public void testGetNameById_NotFound(){

        // 1. Arrange: Tell database to find nothing for ID 99
        when(repository.findById(99L)).thenReturn(Optional.empty());

        // 2. Act & Assert: Verify the service throws an exception when it gets nothing back
        Assertions.assertThrows(ResponseStatusException.class, () -> service.getNameById(99L));
    }

    @Test
    public void testGetAllNames_CollectionsAndStreams() {

        // Setup fake data and rules
        NameEntry validName1 = new NameEntry("Vincent");
        NameEntry validName2 = new NameEntry("Alex");
        NameEntry invalidName = new NameEntry("K"); // Too short (only 2 char)

        // Put them all into a standard list
        List<NameEntry> testList = new LinkedList<NameEntry>();
        testList.add(validName1);
        testList.add(validName2);
        testList.add(invalidName);

        // Tell the repository if the service asks for all names, hand it this fake list
        when(repository.findAll()).thenReturn(testList);

        // Run the method
        List<NameEntry> result = service.getAllNames();

        // Assert to prove that the filter did its job

        // Final filtered list only have 2 names and check those names
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(validName1, result.get(0));
        Assertions.assertEquals(validName2, result.get(1));

    }
}
