package com.example.ProjetDs.Controller.Api;
import com.example.ProjetDs.Dto.CreateInscriptionRequest;
import com.example.ProjetDs.Dto.EtudiantInscriptionDTO;
import com.example.ProjetDs.Dto.InscriptionDTO;
import com.example.ProjetDs.Service.InscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscriptions")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class InscriptionController {

    private final InscriptionService inscriptionService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<InscriptionDTO>> getAllInscriptions() {
        return ResponseEntity.ok(inscriptionService.getAllInscriptions());
    }

    @GetMapping("/cours/{coursId}/etudiants")
    public ResponseEntity<List<EtudiantInscriptionDTO>> getEtudiantsInscritsByCours(
            @PathVariable Long coursId) {
        List<EtudiantInscriptionDTO> etudiants =
                inscriptionService.getEtudiantsInscritsByCours(coursId);
        return ResponseEntity.ok(etudiants);
    }
    @GetMapping("/etudiant/{etudiantId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ETUDIANT', 'FORMATEUR')")
    public ResponseEntity<List<InscriptionDTO>> getInscriptionsByEtudiant(@PathVariable Long etudiantId) {
        return ResponseEntity.ok(inscriptionService.getInscriptionsByEtudiant(etudiantId));
    }

    @GetMapping("/cours/{coursId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<InscriptionDTO>> getInscriptionsByCours(@PathVariable Long coursId) {
        return ResponseEntity.ok(inscriptionService.getInscriptionsByCours(coursId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'ETUDIANT')")
    public ResponseEntity<InscriptionDTO> createInscription(@Valid @RequestBody CreateInscriptionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(inscriptionService.createInscription(request));
    }

    @PatchMapping("/{id}/cancel")
    @PreAuthorize("hasAnyRole('ADMIN', 'ETUDIANT')")
    public ResponseEntity<Void> cancelInscription(@PathVariable Long id) {
        inscriptionService.cancelInscription(id);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteInscription(@PathVariable Long id) {
        inscriptionService.deleteInscription(id);
        return ResponseEntity.noContent().build();
    }
}