package com.crud_etudiant.my_app2.repository;


import com.crud_etudiant.my_app2.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    
    // Méthodes dérivées - Spring Data les implémente automatiquement!
    
    // Trouver par email
    Optional<Etudiant> findByEmail(String email);
    
    // Trouver par nom (ignorer la casse)
    List<Etudiant> findByNomContainingIgnoreCase(String nom);
    
    // Vérifier si un email existe
    boolean existsByEmail(String email);
    
    // Trouver par filière
    List<Etudiant> findByFiliere(String filiere);
    
    // Trouver par nom et filière
    List<Etudiant> findByNomContainingIgnoreCaseAndFiliere(String nom, String filiere);
    
    // Requête personnalisée avec JPQL
    @Query("SELECT e FROM Etudiant e WHERE e.nom LIKE %:nom% OR e.email LIKE %:email%")
    List<Etudiant> findByNomOrEmail(@Param("nom") String nom, @Param("email") String email);
    
    // Compter le nombre d'étudiants par filière
    @Query("SELECT e.filiere, COUNT(e) FROM Etudiant e GROUP BY e.filiere")
    List<Object[]> countByFiliere();
}
