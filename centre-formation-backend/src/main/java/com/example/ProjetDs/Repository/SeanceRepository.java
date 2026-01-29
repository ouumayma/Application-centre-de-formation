package com.example.ProjetDs.Repository;
import com.example.ProjetDs.Entity.Seance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SeanceRepository extends JpaRepository<Seance, Long> {

    List findByCoursId(Long coursId);

    @Query("SELECT s FROM Seance s WHERE s.cours.id = :coursId " +
            "AND s.dateDebut BETWEEN :debut AND :fin")
    List findSeancesByCoursAndPeriode(Long coursId, LocalDateTime debut, LocalDateTime fin);

    @Query("SELECT s FROM Seance s JOIN s.cours c JOIN c.inscriptions i " +
            "WHERE i.etudiant.id = :etudiantId AND s.dateDebut BETWEEN :debut AND :fin")
    List findSeancesByEtudiantAndPeriode(Long etudiantId, LocalDateTime debut, LocalDateTime fin);

    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END FROM Seance s " +
            "WHERE s.cours.formateur.id = :formateurId " +
            "AND ((s.dateDebut <= :fin AND s.dateFin >= :debut))")
    boolean hasFormateurConflict(Long formateurId, LocalDateTime debut, LocalDateTime fin);

}
