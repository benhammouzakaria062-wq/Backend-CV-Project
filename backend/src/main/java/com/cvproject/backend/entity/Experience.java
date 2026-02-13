package com.cvproject.backend.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity 
@Data
public class Experience {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String poste;
    private String entreprise;
    private String periode;
    private String description;
}