package com.example.ProjetDs.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "notes", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"etudiant_id", "cours_id", "type_evaluation"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double valeur;

    @Column(name = "type_evaluation", nullable = false)
    @Enumerated(EnumType.STRING)
    private TypeEvaluation typeEvaluation;

    @Column(name = "date_evaluation")
    private LocalDate dateEvaluation;

    @Column(length = 500)
    private String commentaire;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "etudiant_id", nullable = false)
    @JsonIgnore
    private Etudiant etudiant;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cours_id", nullable = false)
    @JsonIgnore
    private Cours cours;

    @PrePersist
    public void prePersist() {
        if (dateEvaluation == null) {
            dateEvaluation = LocalDate.now();
        }
    }
}

