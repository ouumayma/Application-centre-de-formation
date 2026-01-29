package com.example.ProjetDs.Controller.Api;

import com.example.ProjetDs.Dto.FormateurDTO;
import com.example.ProjetDs.Dto.UpdateProfilFormateurDTO;
import com.example.ProjetDs.Entity.User;
import com.example.ProjetDs.Service.FormateurService;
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
@RequestMapping("/api/formateurs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class FormateurController {

    private final FormateurService formateurService;

    @GetMapping
    public ResponseEntity<List<FormateurDTO>> getAllFormateurs() {
        return ResponseEntity.ok(formateurService.getAllFormateurs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FormateurDTO> getFormateurById(@PathVariable Long id) {
        return ResponseEntity.ok(formateurService.getFormateurById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<FormateurDTO> getFormateurByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(formateurService.getFormateurByUserId(userId));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FormateurDTO> createFormateur(@RequestBody FormateurDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(formateurService.createFormateur(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'FORMATEUR')")
    public ResponseEntity<FormateurDTO> updateFormateur(
            @PathVariable Long id,
            @RequestBody FormateurDTO dto) {
        return ResponseEntity.ok(formateurService.updateFormateur(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFormateur(@PathVariable Long id) {
        formateurService.deleteFormateur(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/profil/{userId}")
    @PreAuthorize("hasRole('FORMATEUR')")
    public ResponseEntity<?> updateProfilFormateur(
            @PathVariable Long userId,
            @RequestBody UpdateProfilFormateurDTO dto,
            Authentication authentication) {

        User currentUser = (User) authentication.getPrincipal();

        if (!currentUser.getId().equals(userId)) {
            throw new AccessDeniedException("Accès refusé");
        }

        formateurService.updateProfil(userId, dto);
        return ResponseEntity.ok(Map.of("message", "Profil formateur mis à jour avec succès"));
    }

}