package com.example.ProjetDs.Repository;
import com.example.ProjetDs.Entity.Formateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface FormateurRepository extends JpaRepository<Formateur, Long> {
 Optional<Formateur> findByEmail(String email);
 List<Formateur> findBySpecialiteContainingIgnoreCase(String specialite);
 Optional<Formateur> findByUserId(Long userId);

}
