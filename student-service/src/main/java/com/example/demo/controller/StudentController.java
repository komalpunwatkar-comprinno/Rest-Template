package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;

@RestController

public class StudentController {
    private final StudentService studentService;

    public StudentController( StudentService studentService) {

        this.studentService = studentService;
    }

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/courses-from-service")
    public Object getCourses() {

        String url =
                "http://localhost:8082/courses";

        return restTemplate.getForObject(
                url,
                Object.class
        );
    }

    @PostMapping("/students")
    public String addStudent( @Valid
            @RequestBody Student student) {

        studentService.addStudent(student);

        return "Student Added Successfully";
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(
            @PathVariable int id) {

        studentService.deleteStudent(id);

        return "Student Deleted Successfully";
    }

    @GetMapping("/students")
    public List<Student> getStudents() {

        return studentService.getStudents();
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable int id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id)
        );
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        return ResponseEntity.ok(
                studentService.updateStudent(
                        id,
                        updatedStudent
                )
        );
    }
}
