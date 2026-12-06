package AutoLoc.repository;

import AutoLoc.domain.CategorieVehicle;
import AutoLoc.domain.StatutVehicle;
import AutoLoc.domain.Vehicle;
import AutoLoc.dto.VehiculeDTO;
import org.springframework.data.jpa.repository.JpaRepository;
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
}
