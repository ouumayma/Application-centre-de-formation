package com.example.ProjetDs.Dto;


import lombok.Data;

@Data
public class MoyenneDTO {
    private Long etudiantId;
    private String etudiantNom;
    private String etudiantPrenom;
    private Double moyenneGenerale;
    private Double moyenneParCours;
    private Integer nombreNotes;

    // Pour les statistiques par cours
    private Long coursId;
    private String coursTitre;
    private Double moyenneCours;
}