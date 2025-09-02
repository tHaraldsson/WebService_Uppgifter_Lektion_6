package org.example.webservice_uppgifter_lektion_6.controller;

import org.example.webservice_uppgifter_lektion_6.model.Student;
import org.example.webservice_uppgifter_lektion_6.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentRepository studentRepository;

    @GetMapping()
    public ResponseEntity<List<Student>> getAllStudents() {

        return ResponseEntity.ok(studentRepository.findAll());
    }

    @PostMapping()
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        return ResponseEntity.ok(studentRepository.save(student));
    }
}
