package com.example.ProjetDs.Service;

import com.example.ProjetDs.Dto.*;
import com.example.ProjetDs.Entity.*;
import com.example.ProjetDs.Repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;
    private final EtudiantRepository etudiantRepository;
    private final CoursRepository coursRepository;
    private final InscriptionRepository inscriptionRepository;


    // Toutes les notes (admin/formateur)
    @Transactional
    public List<NoteDTO> getAllNotes() {
        return noteRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Notes d'un étudiant spécifique
    @Transactional
    public List<NoteDTO> getNotesByEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Notes d'un cours spécifique
    @Transactional
    public List<NoteDTO> getNotesByCours(Long coursId) {
        return noteRepository.findByCoursId(coursId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Notes d'un étudiant dans un cours spécifique
    @Transactional
    public List<NoteDTO> getNotesByEtudiantAndCours(Long etudiantId, Long coursId) {
        return noteRepository.findByEtudiantIdAndCoursId(etudiantId, coursId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Moyenne générale d'un étudiant
    @Transactional
    public Double getMoyenneEtudiant(Long etudiantId) {
        Double moyenne = noteRepository.calculateMoyenneGenerale(etudiantId);
        return moyenne != null ? Math.round(moyenne * 100.0) / 100.0 : 0.0;
    }

    // Moyenne d'un étudiant dans un cours spécifique
    @Transactional
    public Double getMoyenneEtudiantByCours(Long etudiantId, Long coursId) {
        Double moyenne = noteRepository.calculateMoyenneByEtudiantAndCours(etudiantId, coursId);
        return moyenne != null ? Math.round(moyenne * 100.0) / 100.0 : 0.0;
    }

    // Moyenne globale d'un cours
    @Transactional
    public Double getMoyenneCours(Long coursId) {
        Double moyenne = noteRepository.calculateMoyenneCours(coursId);
        return moyenne != null ? Math.round(moyenne * 100.0) / 100.0 : 0.0;
    }

    // Statistiques d'un cours
    @Transactional
    public Map<String, Object> getStatistiquesCours(Long coursId) {
        List<NoteDTO> notes = getNotesByCours(coursId);
        Double moyenneCours = getMoyenneCours(coursId);

        Map<String, Object> stats = new HashMap<>();
        stats.put("nombreNotes", notes.size());
        stats.put("moyenne", moyenneCours);

        if (!notes.isEmpty()) {
            double max = notes.stream().mapToDouble(NoteDTO::getValeur).max().orElse(0.0);
            double min = notes.stream().mapToDouble(NoteDTO::getValeur).min().orElse(0.0);
            double ecartType = calculateEcartType(notes.stream().mapToDouble(NoteDTO::getValeur).toArray());

            stats.put("noteMax", max);
            stats.put("noteMin", min);
            stats.put("ecartType", Math.round(ecartType * 100.0) / 100.0);

            Map<String, Long> distribution = notes.stream()
                    .collect(Collectors.groupingBy(
                            n -> getIntervalNote(n.getValeur()),
                            Collectors.counting()
                    ));
            stats.put("distribution", distribution);
        }

        return stats;
    }

    // Classement des étudiants par cours
    @Transactional
    public List<MoyenneDTO> getClassementEtudiantsByCours(Long coursId) {
        List<Inscription> inscriptions = inscriptionRepository.findByCoursIdWithEtudiant(coursId);

        return inscriptions.stream()
                .map(inscription -> {
                    Etudiant etudiant = inscription.getEtudiant();
                    Double moyenne = getMoyenneEtudiantByCours(etudiant.getId(), coursId);

                    MoyenneDTO dto = new MoyenneDTO();
                    dto.setEtudiantId(etudiant.getId());
                    dto.setEtudiantNom(etudiant.getNom());
                    dto.setEtudiantPrenom(etudiant.getPrenom());
                    dto.setMoyenneParCours(moyenne);
                    dto.setCoursId(coursId);
                    coursRepository.findById(coursId).ifPresent(cours -> {
                        dto.setCoursTitre(cours.getTitre());
                    });

                    return dto;
                })
                .sorted((d1, d2) -> Double.compare(d2.getMoyenneParCours(), d1.getMoyenneParCours()))
                .collect(Collectors.toList());
    }

    // Création d'une note
    @Transactional
    public NoteDTO createNote(CreateNoteRequest request) {
        boolean isInscrit = inscriptionRepository
                .findByEtudiantIdAndCoursId(request.getEtudiantId(), request.getCoursId())
                .isPresent();

        if (!isInscrit) {
            throw new RuntimeException("L'étudiant n'est pas inscrit à ce cours");
        }

        Etudiant etudiant = etudiantRepository.findById(request.getEtudiantId())
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé"));

        Cours cours = coursRepository.findById(request.getCoursId())
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));

        if (request.getValeur() < 0 || request.getValeur() > 20) {
            throw new RuntimeException("La note doit être comprise entre 0 et 20");
        }

        List<Note> existingNotes = noteRepository.findByEtudiantIdAndCoursId(
                request.getEtudiantId(), request.getCoursId());

        boolean noteTypeExists = existingNotes.stream()
                .anyMatch(n -> n.getTypeEvaluation().name().equals(request.getTypeEvaluation()));

        if (noteTypeExists) {
            throw new RuntimeException("Une note de type " + request.getTypeEvaluation() +
                    " existe déjà pour cet étudiant dans ce cours");
        }

        Note note = new Note();
        note.setValeur(request.getValeur());
        note.setTypeEvaluation(TypeEvaluation.valueOf(request.getTypeEvaluation()));
        note.setDateEvaluation(request.getDateEvaluation() != null ? request.getDateEvaluation() : LocalDate.now());
        note.setCommentaire(request.getCommentaire());
        note.setEtudiant(etudiant);
        note.setCours(cours);

        note = noteRepository.save(note);
        return convertToDTO(note);
    }

    // Mise à jour d'une note
    @Transactional
    public NoteDTO updateNote(Long id, CreateNoteRequest request) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note non trouvée"));

        if (request.getValeur() != null) {
            if (request.getValeur() < 0 || request.getValeur() > 20) {
                throw new RuntimeException("La note doit être comprise entre 0 et 20");
            }
            note.setValeur(request.getValeur());
        }

        if (request.getTypeEvaluation() != null) {
            note.setTypeEvaluation(TypeEvaluation.valueOf(request.getTypeEvaluation()));
        }

        if (request.getDateEvaluation() != null) {
            note.setDateEvaluation(request.getDateEvaluation());
        }

        if (request.getCommentaire() != null) {
            note.setCommentaire(request.getCommentaire());
        }

        note = noteRepository.save(note);
        return convertToDTO(note);
    }

    // Suppression d'une note
    @Transactional
    public void deleteNote(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new RuntimeException("Note non trouvée");
        }
        noteRepository.deleteById(id);
    }

    // Conversion null-safe
    private NoteDTO convertToDTO(Note note) {
        NoteDTO dto = new NoteDTO();
        dto.setId(note.getId());
        dto.setValeur(note.getValeur());
        dto.setTypeEvaluation(note.getTypeEvaluation() != null ? note.getTypeEvaluation().name() : null);
        dto.setDateEvaluation(note.getDateEvaluation());
        dto.setCommentaire(note.getCommentaire());

        // Étudiant null-safe
        if (note.getEtudiant() != null) {
            dto.setEtudiantId(note.getEtudiant().getId());
            dto.setEtudiantNom(note.getEtudiant().getNom());
            dto.setEtudiantPrenom(note.getEtudiant().getPrenom());
        }

        // Cours null-safe
        if (note.getCours() != null) {
            dto.setCoursId(note.getCours().getId());
            dto.setCoursTitre(note.getCours().getTitre());
        }

        return dto;
    }

    // Helpers statistiques
    private String getIntervalNote(double note) {
        if (note >= 16) return "16-20";
        else if (note >= 14) return "14-16";
        else if (note >= 12) return "12-14";
        else if (note >= 10) return "10-12";
        else return "0-10";
    }

    private double calculateEcartType(double[] valeurs) {
        double moyenne = Arrays.stream(valeurs).average().orElse(0.0);
        double variance = Arrays.stream(valeurs)
                .map(v -> Math.pow(v - moyenne, 2))
                .average().orElse(0.0);
        return Math.sqrt(variance);
    }
}