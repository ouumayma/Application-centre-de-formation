//package com.example.ProjetDs.Service;
//
//
//import com.example.ProjetDs.Repository.CoursRepository;
//import com.example.ProjetDs.Repository.InscriptionRepository;
//import com.example.ProjetDs.Repository.NoteRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@Service
//@RequiredArgsConstructor
//@Transactional(readOnly = true)
//public class StatistiqueService {
//
//    private final NoteRepository noteRepository;
//    private final InscriptionRepository inscriptionRepository;
//    private final CoursRepository coursRepository;
//
//    public Double getMoyenneGeneraleEtudiant(Long etudiantId) {
//        return noteRepository.calculateMoyenneGenerale(etudiantId);
//    }
//
//    public Double getMoyenneCours(Long coursId) {
//        return noteRepository.calculateMoyenneCours(coursId);
//    }
//
//    public Double getTauxReussiteCours(Long coursId) {
//        Double moyenneCours = getMoyenneCours(coursId);
//        return moyenneCours != null && moyenneCours >= 10 ?
//                (moyenneCours / 20.0) * 100 : 0.0;
//    }
//
//    public Map<String, Object> getDashboardStats() {
//        Map<String, Object> stats = new HashMap<>();
//
//        stats.put("totalEtudiants", inscriptionRepository.count());
//        stats.put("totalCours", coursRepository.count());
//        stats.put("coursPopulaires", coursRepository.findCoursWithMinInscriptions(5));
//
//        return stats;
//    }
//}
