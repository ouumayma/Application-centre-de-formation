package com.example.ProjetDs.Dto;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class UpdateProfilFormateurDTO {

    private String nom;
    private String prenom;
    private String telephone;
    private String ancienMotDePasse;
    private String nouveauMotDePasse;
}
