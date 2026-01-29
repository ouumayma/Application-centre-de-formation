package com.example.ProjetDs.Dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EtudiantDTO {
    private Long id;
    private String matricule;
    private String nom;
    private String prenom;
    private String email;
    private LocalDate dateInscription;
    private LocalDate dateNaissance;
    private String telephone;
    private String adresse;
    private Long groupeId;
    private String groupeNom;
    private Long specialiteId;
    private String specialiteNom;
}
