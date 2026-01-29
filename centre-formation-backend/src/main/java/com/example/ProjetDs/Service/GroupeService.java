package com.example.ProjetDs.Service;

import com.example.ProjetDs.Dto.GroupeDTO;
import com.example.ProjetDs.Entity.Groupe;
import com.example.ProjetDs.Repository.GroupeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class GroupeService {

    private final GroupeRepository groupeRepository;

    public List<GroupeDTO> getAllGroupesWithEtudiants() {
        return groupeRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private GroupeDTO toDTO(Groupe groupe) {
        GroupeDTO dto = new GroupeDTO();
        dto.setId(groupe.getId());
        dto.setCode(groupe.getCode());
        dto.setNom(groupe.getNom());
        dto.setCapaciteMax(groupe.getCapaciteMax());

        // Récupérer les noms complets des étudiants
        List<String> noms = groupe.getEtudiants().stream()
                .map(e -> e.getPrenom() + " " + e.getNom())
                .sorted()
                .toList();

        dto.setEtudiantsNoms(noms);
        return dto;
    }

    public List<Groupe> getAllGroupes() {
        return groupeRepository.findAll();
    }

    public Groupe getGroupeById(Long id) {
        return groupeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Groupe non trouvé"));
    }

    public Groupe createGroupe(Groupe groupe) {
        return groupeRepository.save(groupe);
    }

    public Groupe updateGroupe(Long id, Groupe g) {
        Groupe groupe = getGroupeById(id);
        groupe.setCode(g.getCode());
        groupe.setNom(g.getNom());
        return groupeRepository.save(groupe);
    }

    public void deleteGroupe(Long id) {
        groupeRepository.deleteById(id);
    }}