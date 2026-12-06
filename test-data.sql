-- =====================================================================
-- AutoLoc - Données de test pour les méthodes Spring Data JPA Keywords
-- Base : autoloc_db (MySQL / XAMPP)
-- 1) Lancer l'application une fois (ddl-auto=update crée les tables)
-- 2) Exécuter ce script dans phpMyAdmin / MySQL Workbench
-- IDs à partir de 100 pour éviter les conflits avec des données existantes
-- =====================================================================
USE autoloc_db;

-- ---------- AGENCE ----------
INSERT INTO agence (id_agence, nom, ville, adresse, telephone) VALUES
(100, 'AutoLoc Centre',   'Tunis',    '12 Avenue Habib Bourguiba', '71000100'),
(101, 'AutoLoc Lac',      'Tunis',    'Rue du Lac Malaren, Les Berges du Lac', '71000101'),
(102, 'AutoLoc Sousse',   'Sousse',   '5 Boulevard du 14 Janvier', '73000102'),
(103, 'AutoLoc Sfax',     'Sfax',     '20 Route de Tunis', '74000103');

-- ---------- VEHICLE ----------
-- categorie : CITADINE, BERLINE, SUV, UTILITAIRE | statut : DISPONIBLE, LOUE, MAINTENANCE
INSERT INTO vehicle (id_vehicule, immatriculation, marque, modele, categorie, tarif_journalier, statut, agence_id) VALUES
(100, '100TU1001', 'Peugeot',    '208',     'CITADINE', 80.00,  'DISPONIBLE', 100),
(101, '100TU1002', 'Renault',    'Clio',    'CITADINE', 75.00,  'LOUE',       100),
(102, '100TU1003', 'Volkswagen', 'Passat',  'BERLINE',  150.00, 'DISPONIBLE', 101),
(103, '100TU1004', 'Kia',        'Sportage','SUV',      200.00, 'DISPONIBLE', 101),
(104, '100TU1005', 'Hyundai',    'Tucson',  'SUV',      180.00, 'DISPONIBLE', 102),
(105, '100TU1006', 'Toyota',     'RAV4',    'SUV',      220.00, 'MAINTENANCE',102),
(106, '100TU1007', 'Fiat',       'Doblo',   'UTILITAIRE',110.00,'DISPONIBLE', 103);

-- ---------- EMPLOYEE ----------
-- role : AGENT, MANAGER
INSERT INTO employee (id_employee, nom, prenom, role, agence_id) VALUES
(100, 'Ben Ali',   'Sami',   'MANAGER', 100),
(101, 'Trabelsi',  'Amira',  'AGENT',   100),
(102, 'Gharbi',    'Youssef','AGENT',   100),
(103, 'Jlassi',    'Mouna',  'MANAGER', 102),
(104, 'Haddad',    'Karim',  'AGENT',   103);

-- ---------- EQUIPEMENT ----------
-- (volontairement non liés à des véhicules : évite la récursion JSON Equipement <-> Vehicle)
INSERT INTO equipement (id_equipement, libelle) VALUES
(100, 'GPS intégré'),
(101, 'Support GPS téléphone'),
(102, 'Siège bébé'),
(103, 'Chaînes neige');
