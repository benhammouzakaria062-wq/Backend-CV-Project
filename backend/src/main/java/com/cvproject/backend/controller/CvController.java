package com.cvproject.backend.controller;

import com.cvproject.backend.entity.CV;
import com.cvproject.backend.repository.CvRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cvs")
@CrossOrigin(origins = "*") 
public class CvController {

    private final CvRepository repo;

    public CvController(CvRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public CV createCV(@RequestBody CV cv) {
        return repo.save(cv);
    }

    @GetMapping
    public List<CV> getAllCVs() {
        return repo.findAll();
    }
    
    @GetMapping("/{id}")
    public CV getCV(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
}