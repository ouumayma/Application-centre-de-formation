package com.example.ProjetDs.Dto;

import lombok.Data;

@Data
public class QuizRequest {
    private String topic;
    private int numberOfQuestions;
    private String difficulty; // "Facile", "Moyen", "Difficile"
}
