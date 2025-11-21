package com.fstt.spring.atelier6.controller;

import com.fstt.spring.atelier6.model.Absence;
import com.fstt.spring.atelier6.model.Etudiant;
import com.fstt.spring.atelier6.service.IAbsenceService;
import com.fstt.spring.atelier6.service.IEtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/absences")
public class AbsenceController {

    @Autowired
    private IAbsenceService absenceService;

    @Autowired
    private IEtudiantService etudiantService;

    @GetMapping("/new/{etudiantId}")
    public String showAbsenceForm(@PathVariable Long etudiantId, Model model) {
        Etudiant etudiant = etudiantService.getEtudiantById(etudiantId);
        Absence absence = new Absence();
        absence.setEtudiant(etudiant);

        model.addAttribute("absence", absence);
        model.addAttribute("etudiant", etudiant);
        return "form_absence";
    }

    @PostMapping("/save")
    public String saveAbsence(@ModelAttribute("absence") Absence absence) {
        absenceService.saveAbsence(absence);
        return "redirect:/etudiants";
    }
}