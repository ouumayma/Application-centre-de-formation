package com.example.ProjetDs.Service;

import com.example.ProjetDs.Dto.CoursDTO;
import com.example.ProjetDs.Dto.CreateCoursRequest;
import com.example.ProjetDs.Dto.EtudiantInscriptionDTO;
import com.example.ProjetDs.Entity.*;
import com.example.ProjetDs.Repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CoursService {

    private final CoursRepository coursRepository;
    private final FormateurRepository formateurRepository;
    //    private final SessionPedagogiqueRepository sessionRepository;
    private final InscriptionRepository inscriptionRepository;
    private final NoteRepository noteRepository;
    private final EtudiantRepository etudiantRepository; // 🔹 injecter EtudiantRepository
    @Transactional
    public List<Cours> listCoursesForStudent(Long userId) {
        Etudiant etudiant = etudiantRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Etudiant non trouvé pour le userId: " + userId));

        // ✅ Récupération directe des cours via le repository
        return inscriptionRepository.findCoursByEtudiantId(etudiant.getId());
    }
    public List<CoursDTO> getAllCours() {
        return coursRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // CORRECTION : Modifiez cette méthode pour ne pas utiliser findEtudiantsInscritsByCours
    public List<EtudiantInscriptionDTO> getEtudiantsInscrits(Long coursId) {
        // Vérifier si le cours existe
        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé avec l'ID: " + coursId));

        // Récupérer les inscriptions actives
        List<Inscription> inscriptions = inscriptionRepository.findByCoursId(coursId);

        // Convertir en DTO manuellement
        return inscriptions.stream()
                .map(inscription -> {
                    EtudiantInscriptionDTO dto = new EtudiantInscriptionDTO();

                    // Remplir les informations de l'étudiant
                    if (inscription.getEtudiant() != null) {
                        dto.setEtudiantId(inscription.getEtudiant().getId());
                        dto.setMatricule(inscription.getEtudiant().getMatricule());
                        dto.setNom(inscription.getEtudiant().getNom());
                        dto.setPrenom(inscription.getEtudiant().getPrenom());
                        dto.setEmail(inscription.getEtudiant().getEmail());
                    }

                    // Remplir les informations d'inscription
                    dto.setDateInscription(inscription.getDateInscription().atStartOfDay());
                    dto.setStatut(inscription.getStatut().name());

                    // Ajouter les statistiques de notes
                    if (inscription.getEtudiant() != null) {
                        Double moyenne = noteRepository.calculateMoyenneByEtudiantAndCours(
                                inscription.getEtudiant().getId(), coursId);
                        Integer nbNotes = noteRepository.countByEtudiantIdAndCoursId(
                                inscription.getEtudiant().getId(), coursId);

                        dto.setMoyenne(moyenne != null ? moyenne : 0.0);
                        dto.setNbNotes(nbNotes != null ? nbNotes : 0);
                    }

                    return dto;
                })
                .collect(Collectors.toList());
    }

    public CoursDTO getCoursById(Long id) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours not found"));
        return convertToDTO(cours);
    }

    @Transactional
    public CoursDTO createCours(CreateCoursRequest request) {
        Formateur formateur = formateurRepository.findById(request.getFormateurId())
                .orElseThrow(() -> new RuntimeException("Formateur not found"));

        Cours cours = new Cours();
        cours.setTitre(request.getTitre());
        cours.setDescription(request.getDescription());
        cours.setNbHeures(request.getNbHeures());
        cours.setCoefficient(request.getCoefficient());
        cours.setFormateur(formateur);

//        if (request.getSessionId() != null) {
//            SessionPedagogique session = sessionRepository.findById(request.getSessionId())
//                    .orElseThrow(() -> new RuntimeException("Session not found"));
//            cours.setSession(session);
        //}

        cours = coursRepository.save(cours);
        return convertToDTO(cours);
    }

    @Transactional
    public CoursDTO updateCours(Long id, CreateCoursRequest request) {
        Cours cours = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours not found"));

        if (request.getTitre() != null) cours.setTitre(request.getTitre());
        if (request.getDescription() != null) cours.setDescription(request.getDescription());
        if (request.getNbHeures() != null) cours.setNbHeures(request.getNbHeures());
        if (request.getCoefficient() != null) cours.setCoefficient(request.getCoefficient());

        if (request.getFormateurId() != null) {
            Formateur formateur = formateurRepository.findById(request.getFormateurId())
                    .orElseThrow(() -> new RuntimeException("Formateur not found"));
            cours.setFormateur(formateur);
        }

        cours = coursRepository.save(cours);
        return convertToDTO(cours);
    }

    @Transactional
    public void deleteCours(Long id) {
        coursRepository.deleteById(id);
    }

    public List<CoursDTO> getCoursbyFormateur(Long formateurId) {
        return coursRepository.findByFormateurId(formateurId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private CoursDTO convertToDTO(Cours cours) {
        CoursDTO dto = new CoursDTO();
        dto.setId(cours.getId());
        dto.setCode(cours.getCode());
        dto.setTitre(cours.getTitre());
        dto.setDescription(cours.getDescription());
        dto.setNbHeures(cours.getNbHeures());
        dto.setCoefficient(cours.getCoefficient());

        if (cours.getFormateur() != null) {
            dto.setFormateurId(cours.getFormateur().getId());
            dto.setFormateurNom(cours.getFormateur().getNom() + " " + cours.getFormateur().getPrenom());
        }

//        if (cours.getSession() != null) {
//            dto.setSessionId(cours.getSession().getId());
//            dto.setSessionNom(cours.getSession().getNom());
//        }

        Long nbInscrits = inscriptionRepository.countActiveInscriptionsByCours(cours.getId());
        dto.setNbInscrits(nbInscrits.intValue());

        return dto;
    }
}