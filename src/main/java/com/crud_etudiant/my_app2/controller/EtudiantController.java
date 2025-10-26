package com.crud_etudiant.my_app2.controller;




import com.crud_etudiant.my_app2.entity.*;
import com.crud_etudiant.my_app2.service.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin(origins = "http://localhost:3000") // Pour React plus tard
public class EtudiantController {
    
    private final EtudiantService etudiantService;
    
    @Autowired
    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }
    
    // === ENDPOINTS CRUD ===
    
    // GET /api/etudiants - Récupérer tous les étudiants
    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getAllEtudiants();
    }
    
    // GET /api/etudiants/{id} - Récupérer un étudiant par ID
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getEtudiantById(@PathVariable Long id) {
        Optional<Etudiant> etudiant = etudiantService.getEtudiantById(id);
        return etudiant.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    // POST /api/etudiants - Créer un nouvel étudiant
    @PostMapping
    public ResponseEntity<?> createEtudiant(@Valid @RequestBody Etudiant etudiant) {
        try {
            Etudiant savedEtudiant = etudiantService.createEtudiant(etudiant);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedEtudiant);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    // PUT /api/etudiants/{id} - Mettre à jour un étudiant
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEtudiant(
            @PathVariable Long id, 
            @Valid @RequestBody Etudiant etudiantDetails) {
        try {
            Etudiant updatedEtudiant = etudiantService.updateEtudiant(id, etudiantDetails);
            return ResponseEntity.ok(updatedEtudiant);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    
    // DELETE /api/etudiants/{id} - Supprimer un étudiant
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEtudiant(@PathVariable Long id) {
        try {
            etudiantService.deleteEtudiant(id);
            return ResponseEntity.ok().body("Étudiant supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    
    // === ENDPOINTS DE RECHERCHE ===
    
    // GET /api/etudiants/search?nom=xxx - Rechercher par nom
    @GetMapping("/search")
    public List<Etudiant> searchEtudiants(@RequestParam String nom) {
        return etudiantService.searchByNom(nom);
    }
    
    // GET /api/etudiants/filiere/{filiere} - Rechercher par filière
    @GetMapping("/filiere/{filiere}")
    public List<Etudiant> getEtudiantsByFiliere(@PathVariable String filiere) {
        return etudiantService.getByFiliere(filiere);
    }
    
    // GET /api/etudiants/search/advanced - Recherche avancée
    @GetMapping("/search/advanced")
    public List<Etudiant> advancedSearch(
            @RequestParam(required = false) String nom,
            @RequestParam(required = false) String filiere) {
        
        if (nom != null && filiere != null) {
            return etudiantService.searchByNomAndFiliere(nom, filiere);
        } else if (nom != null) {
            return etudiantService.searchByNom(nom);
        } else if (filiere != null) {
            return etudiantService.getByFiliere(filiere);
        } else {
            return etudiantService.getAllEtudiants();
        }
    }
    
    // GET /api/etudiants/stats/filiere - Statistiques par filière
    @GetMapping("/stats/filiere")
    public List<Object[]> getStatsByFiliere() {
        return etudiantService.getStatsByFiliere();
    }
    
    // GET /api/etudiants/check-email - Vérifier si un email existe
    @GetMapping("/check-email")
    public ResponseEntity<Boolean> checkEmailExists(@RequestParam String email) {
        boolean exists = etudiantService.emailExists(email);
        return ResponseEntity.ok(exists);
    }
}
