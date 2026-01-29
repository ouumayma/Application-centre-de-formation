import { Component } from '@angular/core';
import { AiService } from 'src/app/Services/ai.service';
import { MessageService } from 'primeng/api';

@Component({
    selector: 'app-quiz-generator',
    templateUrl: './quiz-generator.component.html',
    styleUrls: ['./quiz-generator.component.css'],
    providers: [MessageService]
})
export class QuizGeneratorComponent {

    displayDialog: boolean = false;

    topic: string = '';
    nbQuestions: number = 5;
    difficulty: string = 'Moyen';

    difficulties: any[] = [
        { label: 'Facile', value: 'Facile' },
        { label: 'Moyen', value: 'Moyen' },
        { label: 'Difficile', value: 'Difficile' }
    ];

    loading: boolean = false;
    generatedQuiz: any[] | null = null;
    rawContent: string = '';

    constructor(
        private aiService: AiService,
        private messageService: MessageService
    ) { }

    showDialog() {
        this.displayDialog = true;
        this.resetForm();
    }

    resetForm() {
        this.topic = '';
        this.nbQuestions = 5;
        this.difficulty = 'Moyen';
        this.generatedQuiz = null;
        this.loading = false;
    }

    generate() {
        if (!this.topic.trim()) {
            this.messageService.add({ severity: 'warn', summary: 'Attention', detail: 'Le sujet est obligatoire' });
            return;
        }

        this.loading = true;
        this.generatedQuiz = null;

        this.aiService.generateQuiz(this.topic, this.nbQuestions, this.difficulty).subscribe({
            next: (response) => {
                this.rawContent = response.content;
                try {
                    this.generatedQuiz = JSON.parse(response.content);
                } catch (e) {
                    console.error('Erreur parsing JSON', e);
                    this.messageService.add({ severity: 'warn', summary: 'Format', detail: 'Le quiz a été généré mais le format est brut.' });
                }
                this.loading = false;
            },
            error: (err) => {
                console.error(err);
                this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Impossible de générer le quiz' });
                this.loading = false;
            }
        });
    }

    copyToClipboard() {
        if (!this.rawContent) return;
        navigator.clipboard.writeText(this.rawContent).then(() => {
            this.messageService.add({ severity: 'success', summary: 'Copié', detail: 'Quiz copié dans le presse-papier' });
        });
    }
}
