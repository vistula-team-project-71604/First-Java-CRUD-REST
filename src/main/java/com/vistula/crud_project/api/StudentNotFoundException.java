package com.vistula.crud_project.api;

/**
 * Thrown when a student with the given id does not exist.
 * ApiExceptionHandler turns it into 404 Not Found.
 */
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Long id) {
        super("Student with id " + id + " not found");
    }
}
