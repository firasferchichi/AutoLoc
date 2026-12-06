-- =====================================================================
-- AutoLoc - Véhicules de test pour /vehicule/search/*
-- Base : autoloc_db (lancer l'application une fois avant, pour créer les tables)
-- IDs à partir de 200 pour éviter les conflits avec test-data.sql / données existantes
-- =====================================================================
USE autoloc_db;

INSERT INTO agence (id_agence, nom, ville, adresse, telephone) VALUES
(200, 'AutoLoc Sousse Centre', 'Sousse', '10 Avenue Léopold Senghor', '73000200');

INSERT INTO vehicle (id_vehicule, immatriculation, marque, modele, categorie, tarif_journalier, statut, agence_id) VALUES
(200, '200TU2001', 'Peugeot', '208',     'CITADINE', 80.00, 'DISPONIBLE', 200),
(201, '200TU2002', 'Renault', 'Clio',    'CITADINE', 70.00, 'DISPONIBLE', 200),
(202, '200TU2003', 'Kia',     'Picanto', 'CITADINE', 60.00, 'DISPONIBLE', 200);
