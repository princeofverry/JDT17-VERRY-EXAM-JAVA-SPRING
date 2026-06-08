package com.indivaragroup.jdt17.exam.challenge.eight.repository;

import com.indivaragroup.jdt17.exam.challenge.eight.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public void save(Student student) {
        students.add(student);
    }

    public Student findById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id)) // get id dari lombok
                .findFirst()
                .orElse(null);
    }

    public List<Student> findAll() {
        return students;
    }
}
