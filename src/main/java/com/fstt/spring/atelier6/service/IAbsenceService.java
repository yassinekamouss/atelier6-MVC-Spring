package com.fstt.spring.atelier6.service;

import com.fstt.spring.atelier6.model.Absence;

import java.util.List;

public interface IAbsenceService {
    Absence saveAbsence(Absence absence);
    List<Absence> getAllAbsences();
    void deleteAbsence(Long id);
}
