package com.example.ProjetDs.Service;

import com.example.ProjetDs.Dto.CreateInscriptionRequest;
import com.example.ProjetDs.Dto.EtudiantInscriptionDTO;
import com.example.ProjetDs.Dto.InscriptionDTO;
import com.example.ProjetDs.Entity.*;
import com.example.ProjetDs.Repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InscriptionService {

    private final InscriptionRepository inscriptionRepository;
    private final EtudiantRepository etudiantRepository;
    private final CoursRepository coursRepository;
    private final GroupeRepository groupeRepository;

    @Transactional
    public List<InscriptionDTO> getAllInscriptions() {
        return inscriptionRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<InscriptionDTO> getInscriptionsByEtudiant(Long etudiantId) {
        return inscriptionRepository.findByEtudiantId(etudiantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<InscriptionDTO> getInscriptionsByCours(Long coursId) {
        return inscriptionRepository.findByCoursIdWithEtudiant(coursId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<EtudiantInscriptionDTO> getEtudiantsInscritsByCours(Long coursId) {
        // Utilise la nouvelle méthode avec JOIN FETCH
        List<Inscription> inscriptions = inscriptionRepository.findByCoursIdWithEtudiant(coursId);

        return inscriptions.stream()
                .map(inscription -> {
                    Etudiant etudiant = inscription.getEtudiant(); // maintenant chargé !
                    EtudiantInscriptionDTO dto = new EtudiantInscriptionDTO();
                    dto.setEtudiantId(etudiant.getId());
                    dto.setNom(etudiant.getNom());
                    dto.setPrenom(etudiant.getPrenom());
                    dto.setEmail(etudiant.getEmail());
                    dto.setMatricule(etudiant.getMatricule());
                    dto.setDateInscription(inscription.getDateInscription().atStartOfDay());
                    dto.setStatut(inscription.getStatut().toString());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public InscriptionDTO createInscription(CreateInscriptionRequest request) {
        // Vérifier si l'étudiant existe
        Etudiant etudiant = etudiantRepository.findById(request.getEtudiantId())
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));

        // Vérifier si le cours existe
        Cours cours = coursRepository.findById(request.getCoursId())
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));

        // Vérifier si l'inscription existe déjà
        inscriptionRepository.findByEtudiantIdAndCoursId(request.getEtudiantId(), request.getCoursId())
                .ifPresent(inscription -> {
                    throw new RuntimeException("L'étudiant est déjà inscrit à ce cours");
                });

        // Vérifier si le cours fait partie de la spécialité de l'étudiant
        // (Ajoutez cette logique si nécessaire)

        // Vérifier la capacité du groupe si applicable
        Groupe groupe = etudiant.getGroupe();
        if (groupe != null) {
            Long nombreInscrits = inscriptionRepository.countActiveInscriptionsByCours(cours.getId());
            if (nombreInscrits >= groupe.getCapaciteMax()) {
                throw new RuntimeException("La capacité maximale du cours est atteinte");
            }
        }

        // Créer l'inscription
        Inscription inscription = new Inscription();
        inscription.setEtudiant(etudiant);
        inscription.setCours(cours);
        inscription.setDateInscription(LocalDate.now());
        inscription.setStatut(StatutInscription.ACTIVE);

        Inscription savedInscription = inscriptionRepository.save(inscription);
        return convertToDTO(savedInscription);
    }

    @Transactional
    public void cancelInscription(Long id) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription non trouvée"));

        inscription.setStatut(StatutInscription.ANNULEE);
        inscriptionRepository.save(inscription);
    }

    @Transactional
    public void deleteInscription(Long id) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscription non trouvée"));

        inscriptionRepository.delete(inscription);
    }

    private InscriptionDTO convertToDTO(Inscription inscription) {
        InscriptionDTO dto = new InscriptionDTO();
        dto.setId(inscription.getId());
        dto.setDateInscription(inscription.getDateInscription());
        dto.setStatut(inscription.getStatut().toString());

        // Informations étudiant
        Etudiant etudiant = inscription.getEtudiant();
        dto.setEtudiantId(etudiant.getId());
        dto.setEtudiantNom(etudiant.getNom());
        dto.setEtudiantPrenom(etudiant.getPrenom());
        dto.setEtudiantMatricule(etudiant.getMatricule());

        // Informations cours
        Cours cours = inscription.getCours();
        dto.setCoursId(cours.getId());
        dto.setCoursTitre(cours.getTitre());
        dto.setCoursCode(cours.getCode()); // Assurez-vous que Cours a un champ code

        return dto;
    }
}