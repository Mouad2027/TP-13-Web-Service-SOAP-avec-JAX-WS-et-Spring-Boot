package com.example.demo.repositories;

import com.example.demo.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository JPA pour l'entité Compte.
 * Interface héritant de JpaRepository pour fournir automatiquement
 * les opérations CRUD (Create, Read, Update, Delete) sur l'entité Compte.
 * Spring Data JPA génère l'implémentation à l'exécution.
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
}
