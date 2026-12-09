package AutoLoc.service;

import AutoLoc.domain.CategorieVehicle;
import AutoLoc.domain.StatutVehicle;
import AutoLoc.domain.Vehicle;
import AutoLoc.dto.VehicleDTO;
import AutoLoc.dto.VehicleInfoDTO;
import AutoLoc.dto.VehiculeDTO;
import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    List<Vehicle> afficherAllVehicules();
    Vehicle ajouterVehicule(Vehicle vehicule);
    Vehicle modifierVehicule(Long id, Vehicle vehicule);
    Vehicle afficherVehiculeById(Long id);
    void supprimerVehicule(Long id);
    Vehicle affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicle desaffecterEquipement(Long idVehicule, Long idEquipement);

    // Spring Data JPA Keywords
    long compterVehiculesParVilleEtTarif(String ville, BigDecimal min, BigDecimal max);
    List<VehiculeDTO> afficherVehiculesParStatutEtCategorie(StatutVehicle statut, CategorieVehicle categorie);
    List<Vehicle> rechercherParMarque(String marque);
    List<Vehicle> rechercherParTarifSuperieur(BigDecimal tarif);
    List<Vehicle> rechercherParVilleEtStatut(String ville, StatutVehicle statut);

    // ===== JPQL =====
    List<Vehicle> findVehiculesByCategorieOrderByTarifDesc(CategorieVehicle cat);
    List<VehicleInfoDTO> findVehiculeInfoByVille(String ville);
    List<Vehicle> findVehiculesAboveAverageTarif();

    // ===== DTO + MapStruct =====
    Vehicle addVehiculeWithDto(VehicleDTO dto);
}