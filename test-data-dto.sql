-- 1) Rendre email, telephone et num_permis facultatifs dans la table existante
--    (ddl-auto=update ne supprime pas les contraintes NOT NULL déjà créées)
ALTER TABLE client
  MODIFY email VARCHAR(100) NULL,
  MODIFY telephone VARCHAR(20) NULL,
  MODIFY num_permis VARCHAR(50) NULL;

-- 2) Réservations de test (à exécuter APRÈS avoir ajouté les 2 clients via Swagger)
INSERT INTO reservation (date_debut, date_fin, statut, client_id, vehicule_id)
SELECT '2026-12-15', '2026-12-20', 'CONFIRMEE', c.id_client, v.id_vehicule
FROM client c, vehicle v WHERE c.nom = 'Ben Salah' AND v.immatriculation = 'TN-1111';

INSERT INTO reservation (date_debut, date_fin, statut, client_id, vehicule_id)
SELECT '2027-01-05', '2027-01-08', 'EN_ATTENTE', c.id_client, v.id_vehicule
FROM client c, vehicle v WHERE c.nom = 'Ben Salah' AND v.immatriculation = 'TN-9999-ZZ';

INSERT INTO reservation (date_debut, date_fin, statut, client_id, vehicule_id)
SELECT '2026-12-22', '2026-12-24', 'CONFIRMEE', c.id_client, v.id_vehicule
FROM client c, vehicle v WHERE c.nom = 'Trabelsi' AND v.immatriculation = 'TN-2222';
