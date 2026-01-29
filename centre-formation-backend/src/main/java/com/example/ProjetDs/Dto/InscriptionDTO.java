package com.example.ProjetDs.Dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class InscriptionDTO {
    private Long id;
    private LocalDate dateInscription;
    private String statut;
    private Long etudiantId;
    private String etudiantNom;
    private String etudiantPrenom;
    private String etudiantMatricule;
    private Long coursId;
    private String coursTitre;
    private String coursCode;
}
