package com.crud_etudiant.my_app2.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public Map<String, String> home() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Bienvenue dans l'API de Gestion des Étudiants");
        response.put("version", "1.0");
        response.put("auteur", "TonNom");
        response.put("endpoints", "Consulte /api/etudiants pour les opérations CRUD");
        return response;
    }
    
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("database", "PostgreSQL");
        response.put("timestamp", java.time.LocalDateTime.now().toString());
        return response;
    }
}