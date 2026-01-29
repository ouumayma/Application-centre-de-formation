package com.example.ProjetDs.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    @NotNull
    private String role; // ADMIN, FORMATEUR, ETUDIANT
}