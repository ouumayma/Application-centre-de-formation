package com.example.ProjetDs.Dto;
import jakarta.validation.constraints.Email;
import lombok.Data;
import java.time.LocalDate;

@Data
public class UpdateEtudiantRequest {
    private String nom;
    private String prenom;

    @Email
    private String email;

    private LocalDate dateNaissance;
    private String telephone;
    private String adresse;
    private Long groupeId;
    private Long specialiteId;
}