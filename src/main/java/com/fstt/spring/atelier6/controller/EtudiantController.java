package com.fstt.spring.atelier6.controller;

import com.fstt.spring.atelier6.model.Etudiant;
import com.fstt.spring.atelier6.service.IEtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private IEtudiantService etudiantService;

    @GetMapping
    public String listEtudiants(Model model) {
        model.addAttribute("etudiants", etudiantService.getAllEtudiants());
        return "etudiants";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        return "form_etudiant";
    }

    @PostMapping("/save")
    public String saveEtudiant(@ModelAttribute("etudiant") Etudiant etudiant) {
        etudiantService.saveEtudiant(etudiant);
        return "redirect:/etudiants";
    }

    @GetMapping("/delete/{id}")
    public String deleteEtudiant(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
        return "redirect:/etudiants";
    }
}