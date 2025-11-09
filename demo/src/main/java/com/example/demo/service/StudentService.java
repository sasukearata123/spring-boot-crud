package com.example.demo.service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public Student save(Student s) {
        return repo.save(s);
    }

    public List<Student> findAll() {
        return repo.findAll();
    }

    public Student findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Student update(Long id, Student data) {
        Student s = repo.findById(id).orElse(null);
        if (s == null) return null;

        s.setName(data.getName());
        s.setEmail(data.getEmail());
        return repo.save(s);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
