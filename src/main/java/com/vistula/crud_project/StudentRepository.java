package com.vistula.crud_project;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Spring Data generates the query from the method name:
    // SELECT * FROM student WHERE LOWER(name) LIKE LOWER('%' + name + '%')
    List<Student> findByNameContainingIgnoreCase(String name);
}
