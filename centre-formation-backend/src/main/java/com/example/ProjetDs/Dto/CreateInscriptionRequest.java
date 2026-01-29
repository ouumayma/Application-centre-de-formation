package com.example.ProjetDs.Dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateInscriptionRequest {
    @NotNull
    private Long etudiantId;

    @NotNull
    private Long coursId;
}