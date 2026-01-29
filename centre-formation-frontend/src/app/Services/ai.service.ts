import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface QuizRequest {
    topic: string;
    numberOfQuestions: number;
    difficulty: 'Facile' | 'Moyen' | 'Difficile';
}

export interface QuizResponse {
    content: string; // JSON string containing the questions
}

@Injectable({
    providedIn: 'root'
})
export class AiService {

    private apiUrl = 'http://localhost:8080/api/ai/quiz';

    constructor(private http: HttpClient) { }

    generateQuiz(topic: string, nbQuestions: number, difficulty: string): Observable<QuizResponse> {
        const request: QuizRequest = {
            topic,
            numberOfQuestions: nbQuestions,
            difficulty: difficulty as any
        };
        return this.http.post<QuizResponse>(this.apiUrl, request);
    }
}
