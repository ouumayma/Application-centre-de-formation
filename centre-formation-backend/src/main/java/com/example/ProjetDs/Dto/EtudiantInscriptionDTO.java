package com.example.ProjetDs.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EtudiantInscriptionDTO {
    private Long etudiantId;
    private String matricule;
    private String nom;
    private String prenom;
    private String email;
    private LocalDateTime dateInscription;
    private String statut;

    // Optionnel : ajouter des statistiques de notes
    private Double moyenne;
    private Integer nbNotes;

}
