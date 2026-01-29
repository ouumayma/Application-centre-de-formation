package com.example.ProjetDs.Service;

import com.example.ProjetDs.Dto.FormateurDTO;
import com.example.ProjetDs.Dto.UpdateProfilFormateurDTO;
import com.example.ProjetDs.Entity.Formateur;
import com.example.ProjetDs.Entity.User;
import com.example.ProjetDs.Repository.FormateurRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FormateurService {

    private final FormateurRepository formateurRepository;
    private final AuthService authService;

    public List<FormateurDTO> getAllFormateurs() {
        return formateurRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public FormateurDTO getFormateurById(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur not found"));
        return convertToDTO(formateur);
    }

    public FormateurDTO getFormateurByUserId(Long userId) {
        Formateur formateur = formateurRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Formateur not trouvé pour cet utilisateur"));
        return convertToDTO(formateur);
    }

    @Transactional
    public FormateurDTO createFormateur(FormateurDTO dto) {
        Formateur formateur = new Formateur();
        formateur.setNom(dto.getNom());
        formateur.setPrenom(dto.getPrenom());
        formateur.setSpecialite(dto.getSpecialite());
        formateur.setEmail(dto.getEmail());
        formateur.setTelephone(dto.getTelephone());
        formateur.setGrade(dto.getGrade());

        formateur = formateurRepository.save(formateur);
        return convertToDTO(formateur);
    }

    @Transactional
    public FormateurDTO updateFormateur(Long id, FormateurDTO dto) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Formateur not found"));

        if (dto.getNom() != null)
            formateur.setNom(dto.getNom());
        if (dto.getPrenom() != null)
            formateur.setPrenom(dto.getPrenom());
        if (dto.getSpecialite() != null)
            formateur.setSpecialite(dto.getSpecialite());
        if (dto.getEmail() != null)
            formateur.setEmail(dto.getEmail());
        if (dto.getTelephone() != null)
            formateur.setTelephone(dto.getTelephone());
        if (dto.getGrade() != null)
            formateur.setGrade(dto.getGrade());

        formateur = formateurRepository.save(formateur);
        return convertToDTO(formateur);
    }

    @Transactional
    public void deleteFormateur(Long id) {
        formateurRepository.deleteById(id);
    }

    private FormateurDTO convertToDTO(Formateur formateur) {
        FormateurDTO dto = new FormateurDTO();
        dto.setId(formateur.getId());
        dto.setNom(formateur.getNom());
        dto.setPrenom(formateur.getPrenom());
        dto.setSpecialite(formateur.getSpecialite());
        dto.setEmail(formateur.getEmail());
        dto.setTelephone(formateur.getTelephone());
        dto.setGrade(formateur.getGrade());
        return dto;
    }

    @Transactional
    public void updateProfil(Long userId, UpdateProfilFormateurDTO dto) {

        Formateur formateur = formateurRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));

        User user = formateur.getUser();

        if (dto.getNom() != null) {
            formateur.setNom(dto.getNom());
        }
        if (dto.getPrenom() != null) {
            formateur.setPrenom(dto.getPrenom());
        }
        if (dto.getTelephone() != null) {
            formateur.setTelephone(dto.getTelephone());
        }

        authService.updatePassword(user, dto.getAncienMotDePasse(), dto.getNouveauMotDePasse());
    }

}
