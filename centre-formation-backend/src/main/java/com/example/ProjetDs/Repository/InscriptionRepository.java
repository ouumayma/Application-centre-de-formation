package com.example.ProjetDs.Repository;
import com.example.ProjetDs.Dto.EtudiantInscriptionDTO;
import com.example.ProjetDs.Entity.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
    List<Inscription> findByEtudiantId(Long etudiantId);

    // CORRECTION : Utilisez une requête JPQL explicite
    //    @Query("SELECT i FROM Inscription i WHERE i.cours.id = :coursId AND i.statut = 'ACTIVE'")
    //    List<Inscription> findByCoursId(@Param("coursId") Long coursId);

    Optional<Inscription> findByEtudiantIdAndCoursId(Long etudiantId, Long coursId);
    @Query("SELECT i FROM Inscription i JOIN FETCH i.etudiant WHERE i.cours.id = :coursId AND i.statut = 'ACTIVE'")
    List<Inscription> findByCoursIdWithEtudiant(@Param("coursId") Long coursId);

    // SUPPRIMEZ cette ligne problématique :
    // List<EtudiantInscriptionDTO> findEtudiantsInscritsByCours(@Param("coursId") Long coursId);

    @Query("SELECT COUNT(i) FROM Inscription i WHERE i.cours.id = :coursId AND i.statut = 'ACTIVE'")
    Long countActiveInscriptionsByCours(@Param("coursId") Long coursId);
    @Query("SELECT i.cours FROM Inscription i WHERE i.etudiant.id = :etudiantId AND i.statut = 'ACTIVE'")
    List<com.example.ProjetDs.Entity.Cours> findCoursByEtudiantId(@Param("etudiantId") Long etudiantId);
    @Query("SELECT i FROM Inscription i WHERE i.cours.id = :coursId AND i.statut = 'ACTIVE'")
    List<Inscription> findByCoursId(@Param("coursId") Long coursId);

}