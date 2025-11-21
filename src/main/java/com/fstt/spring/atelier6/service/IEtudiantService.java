package com.fstt.spring.atelier6.service;

import com.fstt.spring.atelier6.model.Etudiant;

import java.util.List;

public interface IEtudiantService {
    Etudiant saveEtudiant(Etudiant etudiant);
    List<Etudiant> getAllEtudiants();
    Etudiant getEtudiantById(Long id);
    void deleteEtudiant(Long id);
}