package com.example.ProjetDs.Dto;

import lombok.Data;

@Data
public class UpdateProfilEtudiantDTO {
    private String nom;
    private String prenom;
    private String telephone;
    private String adresse;
    private String ancienMotDePasse;
    private String nouveauMotDePasse;
}
