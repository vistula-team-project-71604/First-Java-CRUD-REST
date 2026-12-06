package com.vistula.crud_project.api;

import com.vistula.crud_project.StudentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Implemented by student 72661 (team collaboration).
 */
@RestController
public class StatisticsController {

    public record Statistics(long totalCustomers, String contributorStudentId) {
    }

    private final StudentRepository repository;

    public StatisticsController(StudentRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/students/statistics")
    public Statistics statistics() {
        return new Statistics(repository.count(), "72661");
    }
}
