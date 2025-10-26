package com.crud_etudiant.my_app2.service;


import com.crud_etudiant.my_app2.entity.Etudiant;
import com.crud_etudiant.my_app2.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EtudiantService {
    
    private final EtudiantRepository etudiantRepository;
    
    @Autowired
    public EtudiantService(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }
    
    // === CRUD BASIQUE ===
    
    // Récupérer tous les étudiants
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }
    
    // Récupérer un étudiant par son ID
    public Optional<Etudiant> getEtudiantById(Long id) {
        return etudiantRepository.findById(id);
    }
    
    // Créer un nouvel étudiant
    public Etudiant createEtudiant(Etudiant etudiant) {
        // Vérifier si l'email existe déjà
        if (etudiantRepository.existsByEmail(etudiant.getEmail())) {
            throw new RuntimeException("Un étudiant avec cet email existe déjà: " + etudiant.getEmail());
        }
        return etudiantRepository.save(etudiant);
    }
    
    // Mettre à jour un étudiant
    public Etudiant updateEtudiant(Long id, Etudiant etudiantDetails) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'id: " + id));
        
        // Vérifier si le nouvel email est déjà utilisé par un autre étudiant
        Optional<Etudiant> existingWithEmail = etudiantRepository.findByEmail(etudiantDetails.getEmail());
        if (existingWithEmail.isPresent() && !existingWithEmail.get().getId().equals(id)) {
            throw new RuntimeException("Cet email est déjà utilisé par un autre étudiant: " + etudiantDetails.getEmail());
        }
        
        // Mettre à jour les champs
        etudiant.setNom(etudiantDetails.getNom());
        etudiant.setEmail(etudiantDetails.getEmail());
        etudiant.setTelephone(etudiantDetails.getTelephone());
        etudiant.setFiliere(etudiantDetails.getFiliere());
        
        return etudiantRepository.save(etudiant);
    }
    
    // Supprimer un étudiant
    public void deleteEtudiant(Long id) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'id: " + id));
        
        etudiantRepository.delete(etudiant);
    }
    
    // === MÉTHODES DE RECHERCHE ===
    
    // Rechercher par nom
    public List<Etudiant> searchByNom(String nom) {
        return etudiantRepository.findByNomContainingIgnoreCase(nom);
    }
    
    // Rechercher par filière
    public List<Etudiant> getByFiliere(String filiere) {
        return etudiantRepository.findByFiliere(filiere);
    }
    
    // Rechercher par nom et filière
    public List<Etudiant> searchByNomAndFiliere(String nom, String filiere) {
        return etudiantRepository.findByNomContainingIgnoreCaseAndFiliere(nom, filiere);
    }
    
    // Rechercher par nom ou email
    public List<Etudiant> searchByNomOrEmail(String searchTerm) {
        return etudiantRepository.findByNomOrEmail(searchTerm, searchTerm);
    }
    
    // Vérifier si un email existe
    public boolean emailExists(String email) {
        return etudiantRepository.existsByEmail(email);
    }
    
    // Récupérer les statistiques par filière
    public List<Object[]> getStatsByFiliere() {
        return etudiantRepository.countByFiliere();
    }
}