package com.example.ProjetDs.Controller.Api;
import com.example.ProjetDs.Dto.CoursDTO;
import com.example.ProjetDs.Dto.CreateCoursRequest;
import com.example.ProjetDs.Dto.EtudiantInscriptionDTO;
import com.example.ProjetDs.Service.CoursService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class CoursController {

    private final CoursService coursService;

    @GetMapping("/{coursId}/etudiants")
    public ResponseEntity<List<EtudiantInscriptionDTO>> getEtudiantsByCours(
            @PathVariable Long coursId) {
        return ResponseEntity.ok(coursService.getEtudiantsInscrits(coursId));
    }
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<CoursDTO>> getAllCours() {
        return ResponseEntity.ok(coursService.getAllCours());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoursDTO> getCoursById(@PathVariable Long id) {
        return ResponseEntity.ok(coursService.getCoursById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<CoursDTO> createCours(@Valid @RequestBody CreateCoursRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(coursService.createCours(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<CoursDTO> updateCours(
            @PathVariable Long id,
            @Valid @RequestBody CreateCoursRequest request) {
        return ResponseEntity.ok(coursService.updateCours(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<Void> deleteCours(@PathVariable Long id) {
        coursService.deleteCours(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/formateur/{formateurId}")
//    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<CoursDTO>> getCoursByFormateur(@PathVariable Long formateurId) {
        return ResponseEntity.ok(coursService.getCoursbyFormateur(formateurId));
    }
}