package com.example.demo.controller;

import com.example.demo.model.JobDiscription;
import com.example.demo.service.JobDiscriptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/JobDiscription")
public class JobDiscriptionController {

    private final JobDiscriptionService service;

    public JobDiscriptionController(JobDiscriptionService service) {
        this.service = service;
    }

    @PostMapping
    public JobDiscription create(@RequestBody JobDiscription s) {
        return service.save(s);
    }

    @GetMapping
    public List<JobDiscription> getAll() {
        return service.findAll();
    }

    @GetMapping("/fewDetails")
    public List<JobDiscription> fewDetails(@RequestBody Map<String, Object> body) {
        return service.fewDetails((Integer) body.get("page"));
    }

    // @GetMapping("/{id}")
    // public Student getOne(@PathVariable Long id) {
    //     return service.findById(id);
    // }

    // @PutMapping("/{id}")
    // public Student update(@PathVariable Long id, @RequestBody Student s) {
    //     return service.update(id, s);
    // }

    // @DeleteMapping("/{id}")
    // public void delete(@PathVariable Long id) {
    //     service.delete(id);
    // }
}
