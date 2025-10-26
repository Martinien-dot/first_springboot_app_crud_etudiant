-- Script d'initialisation de la base de données
-- Ce script s'exécute automatiquement au premier démarrage du conteneur

-- Créer des extensions si nécessaire
-- CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Vérifier que la base existe (créée automatiquement par les variables d'environnement)
SELECT 'Base de données crud_etudiant1_db initialisée avec succès' as status;

-- Tu peux ajouter ici des données initiales si tu veux
-- INSERT INTO etudiants (nom, email, telephone, filiere) VALUES 
-- ('John Doe', 'john.doe@example.com', '0123456789', 'Informatique');