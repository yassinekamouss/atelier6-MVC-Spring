package com.fstt.spring.atelier6.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Cette méthode intercepte la racine "/" (http://localhost:8080)
    @GetMapping("/")
    public String home() {
        // Elle redirige automatiquement vers la liste des étudiants
        return "redirect:/etudiants";
    }
}