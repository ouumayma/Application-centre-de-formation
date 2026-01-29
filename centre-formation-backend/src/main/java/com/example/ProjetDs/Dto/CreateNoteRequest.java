package com.example.ProjetDs.Dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class CreateNoteRequest {
    @NotNull(message = "La valeur est obligatoire")
    @DecimalMin(value = "0.0", message = "La note ne peut pas être inférieure à 0")
    @DecimalMax(value = "20.0", message = "La note ne peut pas dépasser 20")
    private Double valeur;

    @NotNull(message = "Le type d'évaluation est obligatoire")
    private String typeEvaluation; // Supprimez @Pattern pour plus de flexibilité

    @PastOrPresent(message = "La date d'évaluation ne peut pas être dans le futur")
    private LocalDate dateEvaluation;

    @Size(max = 500, message = "Le commentaire ne peut pas dépasser 500 caractères")
    private String commentaire;

    @NotNull(message = "L'ID de l'étudiant est obligatoire")
    private Long etudiantId;

    @NotNull(message = "L'ID du cours est obligatoire")
    private Long coursId;
}