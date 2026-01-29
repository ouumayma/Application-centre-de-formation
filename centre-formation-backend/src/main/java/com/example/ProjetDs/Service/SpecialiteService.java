package com.example.ProjetDs.Service;


import com.example.ProjetDs.Entity.Specialite;
import com.example.ProjetDs.Repository.SpecialiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SpecialiteService {

    private final SpecialiteRepository specialiteRepository;

    public List<Specialite> getAllSpecialites() {
        return specialiteRepository.findAll();
    }

    public Specialite getSpecialiteById(Long id) {
        return specialiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Spécialité non trouvée"));
    }

    public Specialite createSpecialite(Specialite s) {
        return specialiteRepository.save(s);
    }

    public Specialite updateSpecialite(Long id, Specialite s) {
        Specialite specialite = getSpecialiteById(id);
        specialite.setCode(s.getCode());
        specialite.setNom(s.getNom());
        specialite.setDescription(s.getDescription());
        return specialiteRepository.save(specialite);
    }

    public void deleteSpecialite(Long id) {
        specialiteRepository.deleteById(id);
    }}