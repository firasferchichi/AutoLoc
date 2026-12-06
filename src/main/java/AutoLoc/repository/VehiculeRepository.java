package AutoLoc.repository;

import AutoLoc.domain.CategorieVehicle;
import AutoLoc.domain.StatutVehicle;
import AutoLoc.domain.Vehicle;
import AutoLoc.dto.VehicleInfoDTO;
import AutoLoc.dto.VehiculeDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicle, Long> {

    // Partie 1 - Keywords : countBy + association (Agence_Ville) + IgnoreCase + Between
    long countByAgence_VilleIgnoreCaseAndTarifJournalierBetween(String ville, BigDecimal min, BigDecimal max);

    // Partie 2 - Projection DTO : statut + catégorie, triés par tarif décroissant
    List<VehiculeDTO> findByStatutAndCategorieOrderByTarifJournalierDesc(StatutVehicle statut, CategorieVehicle categorie);

    // Recherche : marque contenant ...
    List<Vehicle> findByMarqueContaining(String marque);

    // Recherche : tarif > ..., trié par tarif décroissant
    List<Vehicle> findByTarifJournalierGreaterThanOrderByTarifJournalierDesc(BigDecimal tarif);

    // Recherche : ville de l'agence + statut
    List<Vehicle> findByAgenceVilleAndStatut(String ville, StatutVehicle statut);

    // ===== JPQL =====

    // ORDER BY : véhicules d'une catégorie, du plus cher au moins cher
    @Query("SELECT v FROM Vehicle v WHERE v.categorie = :cat ORDER BY v.tarifJournalier DESC")
    List<Vehicle> findVehiculesByCategorieOrderByTarifDesc(@Param("cat") CategorieVehicle cat);

    // JOIN + DTO : immatriculation, marque et ville de l'agence
    @Query("SELECT new AutoLoc.dto.VehicleInfoDTO(v.immatriculation, v.marque, a.ville) FROM Vehicle v JOIN v.agence a WHERE a.ville = :ville")
    List<VehicleInfoDTO> findVehiculeInfoByVille(@Param("ville") String ville);

    // Sous-requête : véhicules dont le tarif dépasse la moyenne
    @Query("SELECT v FROM Vehicle v WHERE v.tarifJournalier > (SELECT AVG(v2.tarifJournalier) FROM Vehicle v2)")
    List<Vehicle> findVehiculesAboveAverageTarif();
}
