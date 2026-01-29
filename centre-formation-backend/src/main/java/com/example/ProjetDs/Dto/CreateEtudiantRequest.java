package com.example.ProjetDs.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class CreateEtudiantRequest {
    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @Email
    @NotBlank
    private String email;

    private LocalDate dateNaissance;
    private String telephone;
    private String adresse;
    private Long groupeId;
    private Long specialiteId;
}