package com.example.ProjetDs.Controller.Api;

import com.example.ProjetDs.Dto.QuizRequest;
import com.example.ProjetDs.Dto.QuizResponse;
import com.example.ProjetDs.Service.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class QuizController {

    private final AIService aiService;

    @PostMapping("/quiz")
    public ResponseEntity<QuizResponse> generateQuiz(@RequestBody QuizRequest request) {
        String content = aiService.generateQuiz(
                request.getTopic(),
                request.getNumberOfQuestions(),
                request.getDifficulty());
        return ResponseEntity.ok(new QuizResponse(content));
    }
}
