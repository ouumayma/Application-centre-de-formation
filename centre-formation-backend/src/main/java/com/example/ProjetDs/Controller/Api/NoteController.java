package com.example.ProjetDs.Controller.Api;

import com.example.ProjetDs.Dto.*;
import com.example.ProjetDs.Service.NoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class NoteController {

    private final NoteService noteService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<NoteDTO>> getAllNotes() {
        return ResponseEntity.ok(noteService.getAllNotes());
    }

    @GetMapping("/etudiant/{etudiantId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ETUDIANT', 'FORMATEUR')")
    public ResponseEntity<List<NoteDTO>> getNotesByEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(noteService.getNotesByEtudiant(etudiantId));
    }

    @GetMapping("/cours/{coursId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<NoteDTO>> getNotesByCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(noteService.getNotesByCours(coursId));
    }

    @GetMapping("/etudiant/{etudiantId}/cours/{coursId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ETUDIANT', 'FORMATEUR')")
    public ResponseEntity<List<NoteDTO>> getNotesByEtudiantAndCours(
            @PathVariable Long etudiantId,
            @PathVariable Long coursId) {
        return ResponseEntity.ok(noteService.getNotesByEtudiantAndCours(etudiantId, coursId));
    }

    @GetMapping("/moyenne/etudiant/{etudiantId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ETUDIANT', 'FORMATEUR')")
    public ResponseEntity<Double> getMoyenneEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(noteService.getMoyenneEtudiant(etudiantId));
    }

    @GetMapping("/moyenne/etudiant/{etudiantId}/cours/{coursId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ETUDIANT', 'FORMATEUR')")
    public ResponseEntity<Double> getMoyenneEtudiantByCours(
            @PathVariable Long etudiantId,
            @PathVariable Long coursId) {
        return ResponseEntity.ok(noteService.getMoyenneEtudiantByCours(etudiantId, coursId));
    }

    @GetMapping("/moyenne/cours/{coursId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Double> getMoyenneCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(noteService.getMoyenneCours(coursId));
    }

    @GetMapping("/statistiques/cours/{coursId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Map<String, Object>> getStatistiquesCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(noteService.getStatistiquesCours(coursId));
    }

    @GetMapping("/classement/cours/{coursId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<MoyenneDTO>> getClassementEtudiantsByCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(noteService.getClassementEtudiantsByCours(coursId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<NoteDTO> createNote(@Valid @RequestBody CreateNoteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(noteService.createNote(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<NoteDTO> updateNote(
            @PathVariable Long id,
            @Valid @RequestBody CreateNoteRequest request) {
        return ResponseEntity.ok(noteService.updateNote(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return ResponseEntity.noContent().build();
    }
}