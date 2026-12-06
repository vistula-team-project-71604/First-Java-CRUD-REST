package com.vistula.crud_project;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Adds a few sample students on startup when the database is empty,
 * so the GUI and the REST API have data to show right away.
 * (H2 runs in memory, so the data is reset on every restart.)
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository repository;

    public DataInitializer(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Student("John Smith", "john.smith@example.com", "Computer Science"));
            repository.save(new Student("Anna Kowalska", "anna.kowalska@example.com", "Data Science"));
            repository.save(new Student("Johnny Walker", "johnny.walker@example.com", "Cybersecurity"));
        }
    }
}
