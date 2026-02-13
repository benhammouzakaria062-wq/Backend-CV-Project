package com.cvproject.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class CV {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Personal Info
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String adresse;
    
    // Diplomas / Education (Matches "Diplômes et Études")
    @OneToMany(cascade = CascadeType.ALL)
    private List<Formation> formations;

    // Experience (Matches "Expériences Professionnelles")
    @OneToMany(cascade = CascadeType.ALL)
    private List<Experience> experiences;

    // Skills (Matches "Compétences")
    @OneToMany(cascade = CascadeType.ALL)
    private List<Competence> competences;

    // Languages (Matches "Langues")
    @OneToMany(cascade = CascadeType.ALL)
    private List<Langue> langues;
}