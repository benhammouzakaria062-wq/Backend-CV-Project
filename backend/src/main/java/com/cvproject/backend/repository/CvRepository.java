package com.cvproject.backend.repository;

import com.cvproject.backend.entity.CV;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CvRepository extends JpaRepository<CV, Long> {
}