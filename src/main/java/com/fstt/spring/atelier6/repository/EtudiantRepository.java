package com.fstt.spring.atelier6.repository;

import com.fstt.spring.atelier6.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}