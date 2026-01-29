package com.example.ProjetDs.Repository;

import com.example.ProjetDs.Entity.SessionPedagogique;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionPedagogiqueRepository extends JpaRepository<SessionPedagogique, Long> {
}
