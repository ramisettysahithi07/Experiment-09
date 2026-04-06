package com.university;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final List<Student> students = List.of(
        new Student(1, "Alice", "Computer Science", 2),
        new Student(2, "Bob", "Mathematics", 3),
        new Student(3, "Charlie", "Physics", 1)
    );

    // Valid ID → returns student | Invalid ID → throws StudentNotFoundException
    @GetMapping("/student/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // Triggers InvalidInputException for blank or numeric-only names
    @GetMapping("/student/validate/{name}")
    public ResponseEntity<String> validateName(@PathVariable String name) {
        if (name.isBlank() || name.matches("\\d+"))
            throw new InvalidInputException("Student name '" + name + "' is invalid. Name must contain letters.");
        return ResponseEntity.ok("Valid student name: " + name);
    }
}
