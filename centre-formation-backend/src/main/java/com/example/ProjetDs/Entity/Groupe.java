package com.example.ProjetDs.Entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "groupes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Groupe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String nom;

    @Column(name = "capacite_max")
    private Integer capaciteMax;

    @OneToMany(mappedBy = "groupe")
    @JsonIgnore
    private List<Etudiant> etudiants = new ArrayList<>();

    @ManyToMany(mappedBy = "groupes")
    @JsonIgnore
    private List<Cours> cours = new ArrayList<>();
}