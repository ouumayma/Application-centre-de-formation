package com.example.ProjetDs.Repository;

import com.example.ProjetDs.Entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {
    Optional<Cours> findByCode(String code);
    List<Cours> findByFormateurId(Long formateurId);
//    List<Cours> findBySessionId(Long sessionId);

    @Query("SELECT c FROM Cours c WHERE LOWER(c.titre) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(c.code) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Cours> searchCours(String keyword);
}
