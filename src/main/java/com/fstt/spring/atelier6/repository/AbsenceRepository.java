package com.fstt.spring.atelier6.repository;


import com.fstt.spring.atelier6.model.Absence;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AbsenceRepository extends JpaRepository<Absence, Long> {
}