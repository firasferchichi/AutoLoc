package AutoLoc.controller;

import AutoLoc.domain.CategorieVehicle;
import AutoLoc.domain.StatutVehicle;
import AutoLoc.domain.Vehicle;
import AutoLoc.dto.VehicleDTO;
import AutoLoc.dto.VehicleInfoDTO;
import AutoLoc.dto.VehiculeDTO;
import AutoLoc.service.IVehiculeService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping("/all")
    public List<Vehicle> getAllVehicules() {
        return vehiculeService.afficherAllVehicules();
    }

    @PostMapping("/add")
    public Vehicle ajouterVehicule(@RequestBody Vehicle vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/update")
    public Vehicle modifierVehicule(@RequestBody Vehicle vehicule) {
        return vehiculeService.modifierVehicule(vehicule.getIdVehicule(), vehicule);
    }

    @GetMapping("/get/{id}")
    public Vehicle afficherVehicule(@PathVariable Long id) {
        return vehiculeService.afficherVehiculeById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicle affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicle desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // --- Spring Data JPA Keywords ---

    @GetMapping("/count/ville-tarif")
    public long compterParVilleEtTarif(@RequestParam String ville,
                                       @RequestParam BigDecimal min,
                                       @RequestParam BigDecimal max) {
        return vehiculeService.compterVehiculesParVilleEtTarif(ville, min, max);
    }

    @GetMapping("/dto/statut-categorie")
    public List<VehiculeDTO> afficherParStatutEtCategorie(@RequestParam StatutVehicle statut,
                                                         @RequestParam CategorieVehicle categorie) {
        return vehiculeService.afficherVehiculesParStatutEtCategorie(statut, categorie);
    }

    @GetMapping("/search/marque")
    public List<Vehicle> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/search/tarif")
    public List<Vehicle> rechercherParTarif(@RequestParam BigDecimal tarif) {
        return vehiculeService.rechercherParTarifSuperieur(tarif);
    }

    @GetMapping("/search/ville-statut")
    public List<Vehicle> rechercherParVilleEtStatut(@RequestParam String ville,
                                                    @RequestParam StatutVehicle statut) {
        return vehiculeService.rechercherParVilleEtStatut(ville, statut);
    }

    // ===== JPQL =====

    @GetMapping("/jpql/categorie")
    public List<Vehicle> findVehiculesByCategorieOrderByTarifDesc(@RequestParam CategorieVehicle cat) {
        return vehiculeService.findVehiculesByCategorieOrderByTarifDesc(cat);
    }

    @GetMapping("/jpql/ville")
    public List<VehicleInfoDTO> findVehiculeInfoByVille(@RequestParam String ville) {
        return vehiculeService.findVehiculeInfoByVille(ville);
    }

    @GetMapping("/jpql/above-average")
    public List<Vehicle> findVehiculesAboveAverageTarif() {
        return vehiculeService.findVehiculesAboveAverageTarif();
    }

    // ===== DTO + MapStruct =====

    @PostMapping("/add-dto")
    public Vehicle addVehiculeWithDto(@RequestBody VehicleDTO dto) {
        return vehiculeService.addVehiculeWithDto(dto);
    }
}