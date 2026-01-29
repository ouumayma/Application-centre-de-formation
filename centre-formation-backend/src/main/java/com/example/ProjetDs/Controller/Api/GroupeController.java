package com.example.ProjetDs.Controller.Api;


import com.example.ProjetDs.Dto.GroupeDTO;
import com.example.ProjetDs.Entity.Groupe;
import com.example.ProjetDs.Service.GroupeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groupes")
@RequiredArgsConstructor
public class GroupeController {

    private final GroupeService groupeService;

    // GET /api/groupes → Liste tous les groupes
//    @GetMapping
//    public ResponseEntity<List<Groupe>> getAllGroupes() {
//        List<Groupe> groupes = groupeService.getAllGroupes();
//        return ResponseEntity.ok(groupes);
//    }

    @GetMapping
    public ResponseEntity<List<GroupeDTO>> getAllGroupes() {
        List<GroupeDTO> groupes = groupeService.getAllGroupesWithEtudiants();
        return ResponseEntity.ok(groupes);
    }

    // GET /api/groupes/{id} → Récupère un groupe par ID
    @GetMapping("/{id}")
    public ResponseEntity<Groupe> getGroupeById(@PathVariable Long id) {
        Groupe groupe = groupeService.getGroupeById(id);
        return ResponseEntity.ok(groupe);
    }

    // POST /api/groupes → Crée un nouveau groupe
    @PostMapping
    public ResponseEntity<Groupe> createGroupe(@Valid @RequestBody Groupe groupe) {
        Groupe createdGroupe = groupeService.createGroupe(groupe);
        return new ResponseEntity<>(createdGroupe, HttpStatus.CREATED);
    }

    // PUT /api/groupes/{id} → Met à jour un groupe existant
    @PutMapping("/{id}")
    public ResponseEntity<Groupe> updateGroupe(
            @PathVariable Long id,
            @Valid @RequestBody Groupe groupe) {

        Groupe updatedGroupe = groupeService.updateGroupe(id, groupe);
        return ResponseEntity.ok(updatedGroupe);
    }

    // DELETE /api/groupes/{id} → Supprime un groupe
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGroupe(@PathVariable Long id) {
        groupeService.deleteGroupe(id);
        return ResponseEntity.noContent().build();
    }

    // Bonus : Recherche par code (utile pour les groupes)
    @GetMapping("/code/{code}")
    public ResponseEntity<Groupe> getGroupeByCode(@PathVariable String code) {
        // Si tu veux ajouter cette méthode dans le service plus tard :
        // return groupeService.findByCode(code)

        // Pour l'instant on simule via findAll (à optimiser)
        return groupeService.getAllGroupes().stream()
                .filter(g -> g.getCode().equalsIgnoreCase(code))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}