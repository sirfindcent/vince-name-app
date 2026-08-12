package com.vince.backend;

import com.vince.backend.model.NameEntry;
import com.vince.backend.repository.NameRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

// Takes all the configured components and launches the spring boot server so the entire application can run.

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}
    @Bean
    public CommandLineRunner seedDatabase(NameRepository repository) {
        return args -> {
            NameEntry testEntry = new NameEntry();
            testEntry.setName("Vincent Jonathan");

            repository.save(testEntry);
            System.out.println("Test name injected into the database");
        };
    }

}
