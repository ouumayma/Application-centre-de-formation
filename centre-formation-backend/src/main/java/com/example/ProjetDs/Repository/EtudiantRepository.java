package com.example.ProjetDs.Repository;
import com.example.ProjetDs.Entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByMatricule(String matricule);
    Optional<Etudiant> findByEmail(String email);
    List<Etudiant> findByGroupeId(Long groupeId);
    List<Etudiant> findBySpecialiteId(Long specialiteId);
    Optional<Etudiant> findByUserId(Long userId);
    @Query("SELECT e FROM Etudiant e WHERE LOWER(e.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(e.prenom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(e.matricule) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Etudiant> searchEtudiants(String keyword);


}
