package com.vince.backend.repository;

import com.vince.backend.model.NameEntry;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import java.util.Optional;

// Takes a real, temporary H2 database and verifies that the application can successfully save and pull actual data records using SQL commands.
// Integration test: Test if the repository actually knows how to talk to real H2 database
@DataJpaTest // Spins up temporary H2 database for this test class and automatically tears it down after

public class NameRepositoryTest {
    @Autowired // Inject the actual database connection
    private NameRepository repository;

    @Test
    public void testSaveAndFindById(){
        NameEntry test = new NameEntry();
        test.setName("test");
        repository.save(test);

        Optional<NameEntry> foundName = repository.findById(test.getId()); // pull it right back out of the database using its newly generated ID
        Assertions.assertTrue(foundName.isPresent()); // data is found
        Assertions.assertEquals(test.getName(), foundName.get().getName());// matching data
    }
}
