package com.example.ProjetDs.Controller.Api;
import com.example.ProjetDs.Dto.CreateEtudiantRequest;
import com.example.ProjetDs.Dto.EtudiantDTO;
import com.example.ProjetDs.Dto.UpdateEtudiantRequest;

import com.example.ProjetDs.Dto.UpdateProfilEtudiantDTO;
import com.example.ProjetDs.Entity.Cours;
import com.example.ProjetDs.Entity.User;
import com.example.ProjetDs.Service.CoursService;
import com.example.ProjetDs.Service.EtudiantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/etudiants")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class EtudiantController {

    private final EtudiantService etudiantService;
    private final CoursService coursService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<EtudiantDTO>> getAllEtudiants() {
        return ResponseEntity.ok(etudiantService.getAllEtudiants());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR', 'ETUDIANT')")
    public ResponseEntity<EtudiantDTO> getEtudiantById(@PathVariable Long id) {
        return ResponseEntity.ok(etudiantService.getEtudiantById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EtudiantDTO> createEtudiant(@Valid @RequestBody CreateEtudiantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(etudiantService.createEtudiant(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'ETUDIANT')")
    public ResponseEntity<EtudiantDTO> updateEtudiant(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEtudiantRequest request) {
        return ResponseEntity.ok(etudiantService.updateEtudiant(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEtudiant(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<List<EtudiantDTO>> searchEtudiants(@RequestParam String keyword) {
        return ResponseEntity.ok(etudiantService.searchEtudiants(keyword));
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<EtudiantDTO> getEtudiantByUserId(@PathVariable Long userId) {
        EtudiantDTO etudiant = etudiantService.getEtudiantByUserId(userId);
        return ResponseEntity.ok(etudiant);
    }

    @GetMapping("/user/{userId}/cours")
    @PreAuthorize("hasRole('ETUDIANT')")
    public List<Cours> getCoursByUserId(
            @PathVariable Long userId,
            Authentication authentication) {

        User user = (User) authentication.getPrincipal();

        if (!user.getId().equals(userId)) {
            throw new AccessDeniedException("Accès refusé");
        }

        return coursService.listCoursesForStudent(userId);
    }
    @PutMapping("/profil/{userId}")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<?> updateProfilEtudiant(
            @PathVariable Long userId,
            @RequestBody UpdateProfilEtudiantDTO dto,
            Authentication authentication) {

        User currentUser = (User) authentication.getPrincipal();

        if (!currentUser.getId().equals(userId)) {
            throw new AccessDeniedException("Accès refusé");
        }

        etudiantService.updateProfil(userId, dto);
        return ResponseEntity.ok(Map.of("message", "Profil étudiant mis à jour avec succès"));
    }

}