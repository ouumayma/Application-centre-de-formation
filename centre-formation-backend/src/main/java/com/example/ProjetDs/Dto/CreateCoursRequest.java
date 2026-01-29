package com.example.ProjetDs.Dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateCoursRequest {
    @NotBlank
    private String titre;

    private String description;

    private Integer nbHeures;

    private Double coefficient;

    @NotNull
    private Long formateurId;

//    private Long sessionId;
}