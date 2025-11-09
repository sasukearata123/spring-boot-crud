package com.example.demo.service;

import com.example.demo.model.JobDiscription;
import com.example.demo.repository.JobDiscriptionRepository;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobDiscriptionService {

    private final JobDiscriptionRepository repo;

    public JobDiscriptionService(JobDiscriptionRepository repo) {
        this.repo = repo;
    }

    public JobDiscription save(JobDiscription s) {
        return repo.save(s);
    }

    public List<JobDiscription> findAll() {
        return repo.findAll();
    }

    public List<JobDiscription> fewDetails(Integer page) {
        Pageable topFive = PageRequest.of(page, 5);
        return repo.findAll(topFive).getContent();
    }

    // public Student findById(Long id) {
    //     return repo.findById(id).orElse(null);
    // }

    // public Student update(Long id, Student data) {
    //     Student s = repo.findById(id).orElse(null);
    //     if (s == null) return null;

    //     s.setName(data.getName());
    //     s.setEmail(data.getEmail());
    //     return repo.save(s);
    // }

    // public void delete(Long id) {
    //     repo.deleteById(id);
    // }
}
