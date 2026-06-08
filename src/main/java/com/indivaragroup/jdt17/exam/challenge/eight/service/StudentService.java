package com.indivaragroup.jdt17.exam.challenge.eight.service;

import com.indivaragroup.jdt17.exam.challenge.eight.model.Student;
import com.indivaragroup.jdt17.exam.challenge.eight.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor // Generates a constructor with required arguments.
public class StudentService {
    private final StudentRepository repository;

    public void addStudent(Student student) {
        repository.save(student);
    }

    public Student getStudent(Long id) {
        return repository.findById(id);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

}
