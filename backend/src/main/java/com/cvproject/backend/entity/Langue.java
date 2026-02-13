package com.cvproject.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Langue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nom;
    private String niveau;
}