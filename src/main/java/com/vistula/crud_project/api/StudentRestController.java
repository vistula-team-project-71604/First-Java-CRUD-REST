package com.vistula.crud_project.api;

import com.vistula.crud_project.Student;
import com.vistula.crud_project.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * REST API for students.
 * Uses the same StudentRepository (same H2 database) as the Vaadin GUI in MainView,
 * so changes made through the API are visible in the GUI and vice versa.
 */
@RestController
@RequestMapping("/api/students")
public class StudentRestController {

    private final StudentRepository repository;

    public StudentRestController(StudentRepository repository) {
        this.repository = repository;
    }

    // GET /api/students            -> all students
    // GET /api/students?name=John  -> students whose name contains "John" (case-insensitive)
    @GetMapping
    public List<Student> getAll(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        return repository.findByNameContainingIgnoreCase(name.trim());
    }

    // GET /api/students/{id} -> 200 OK, or 404 Not Found
    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // POST /api/students -> 201 Created + Location header, or 400 Bad Request
    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody StudentRequest request) {
        Student saved = repository.save(new Student(request.name(), request.email(), request.course()));

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(location).body(saved);
    }

    // PUT /api/students/{id} -> 200 OK, 400 Bad Request, or 404 Not Found
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        student.setName(request.name());
        student.setEmail(request.email());
        student.setCourse(request.course());

        return repository.save(student);
    }

    // DELETE /api/students/{id} -> 204 No Content, or 404 Not Found
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
