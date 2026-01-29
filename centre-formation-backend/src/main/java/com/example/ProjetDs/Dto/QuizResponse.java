package com.example.ProjetDs.Dto;

import lombok.Data;

@Data
public class QuizResponse {
    private String content; // Le contenu généré (JSON ou texte)

    public QuizResponse(String content) {
        this.content = content;
    }
}
