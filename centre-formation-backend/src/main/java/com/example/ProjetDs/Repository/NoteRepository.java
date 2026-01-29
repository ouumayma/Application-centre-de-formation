package com.example.ProjetDs.Repository;

import com.example.ProjetDs.Entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByEtudiantId(Long etudiantId);
    List<Note> findByCoursId(Long coursId);
    List<Note> findByEtudiantIdAndCoursId(Long etudiantId, Long coursId);

    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.etudiant.id = :etudiantId")
    Double calculateMoyenneGenerale(@Param("etudiantId") Long etudiantId);

    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.cours.id = :coursId")
    Double calculateMoyenneCours(@Param("coursId") Long coursId);

    // AJOUTEZ CES DEUX MÉTHODES :

    // Calculer la moyenne d'un étudiant pour un cours spécifique
    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.etudiant.id = :etudiantId AND n.cours.id = :coursId")
    Double calculateMoyenneByEtudiantAndCours(
            @Param("etudiantId") Long etudiantId,
            @Param("coursId") Long coursId);

    // Compter le nombre de notes d'un étudiant pour un cours
    @Query("SELECT COUNT(n) FROM Note n WHERE n.etudiant.id = :etudiantId AND n.cours.id = :coursId")
    Integer countByEtudiantIdAndCoursId(
            @Param("etudiantId") Long etudiantId,
            @Param("coursId") Long coursId);
}