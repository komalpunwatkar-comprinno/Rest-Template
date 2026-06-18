package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.exception.StudentNotFoundException;


import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public List<Student> getStudents() {
        return repo.findAll();
    }

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElseThrow(() ->
                new StudentNotFoundException(
                        "Student not found with id " + id
                ));
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }

    public Student updateStudent(int id, Student updatedStudent) {

        Student existingStudent =
                repo.findById(id).orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id " + id
                        ));

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setAge(updatedStudent.getAge());

        return repo.save(existingStudent);
    }


}