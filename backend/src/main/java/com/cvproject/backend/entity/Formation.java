package com.cvproject.backend.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity 
@Data
public class Formation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String diplome;
    private String etablissement;
    private String annee;
    private String description;
}