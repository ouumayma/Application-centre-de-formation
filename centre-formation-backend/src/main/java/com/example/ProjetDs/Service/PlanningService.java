package com.example.ProjetDs.Service;

import com.example.ProjetDs.Entity.Seance;
import com.example.ProjetDs.Repository.InscriptionRepository;
import com.example.ProjetDs.Repository.SeanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PlanningService {

    private final SeanceRepository seanceRepository;
    private final InscriptionRepository inscriptionRepository;

    public Seance createSeance(Seance seance) {
        // Vérifier les conflits pour le formateur
        if (seanceRepository.hasFormateurConflict(
                seance.getCours().getFormateur().getId(),
                seance.getDateDebut(),
                seance.getDateFin())) {
            throw new RuntimeException("Le formateur a déjà une séance programmée à cette période");
        }

        return (Seance) seanceRepository.save(seance);
    }

    public List<Seance> getSeancesByEtudiant(Long etudiantId, LocalDateTime debut, LocalDateTime fin) {
        return seanceRepository.findSeancesByEtudiantAndPeriode(etudiantId, debut, fin);
    }

    public List<Seance> getSeancesByCours(Long coursId) {
        return seanceRepository.findByCoursId(coursId);
    }

    public boolean hasConflictForEtudiant(Long etudiantId, Long coursId) {
        // Logique pour vérifier les conflits d'horaire pour un étudiant
        List<Seance> seancesCours = seanceRepository.findByCoursId(coursId);
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime futureDate = now.plusMonths(6);

        List<Seance> seancesEtudiant = seanceRepository.findSeancesByEtudiantAndPeriode(
                etudiantId, now, futureDate);

        for (Seance s1 : seancesCours) {
            for (Seance s2 : seancesEtudiant) {
                if (hasTimeConflict(s1, s2)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean hasTimeConflict(Seance s1, Seance s2) {
        return !(s1.getDateFin().isBefore(s2.getDateDebut()) ||
                s1.getDateDebut().isAfter(s2.getDateFin()));
    }
}
