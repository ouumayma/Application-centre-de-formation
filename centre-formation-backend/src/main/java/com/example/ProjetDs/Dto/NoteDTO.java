package com.example.ProjetDs.Dto;
import lombok.Data;
import java.time.LocalDate;

@Data
public class NoteDTO {
    private Long id;
    private Double valeur;
    private String typeEvaluation;
    private LocalDate dateEvaluation;
    private String commentaire;
    private Long etudiantId;
    private String etudiantNom;
    private String etudiantPrenom;
    private Long coursId;
    private String coursTitre;
}
