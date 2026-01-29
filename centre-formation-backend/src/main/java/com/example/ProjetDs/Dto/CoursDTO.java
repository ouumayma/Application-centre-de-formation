package com.example.ProjetDs.Dto;


import lombok.Data;

@Data
public class CoursDTO {
    private Long id;
    private String code;
    private String titre;
    private String description;
    private Integer nbHeures;
    private Double coefficient;
    private Long formateurId;
    private String formateurNom;
//    private Long sessionId;
//    private String sessionNom;
    private Integer nbInscrits;
}