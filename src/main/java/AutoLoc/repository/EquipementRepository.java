package AutoLoc.repository;

import AutoLoc.domain.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipementRepository extends JpaRepository<Equipement, Long> {

    // Partie 1 - Keywords : Containing + IgnoreCase (ex. "gps" -> "GPS intégré", "Support GPS")
    List<Equipement> findByLibelleContainingIgnoreCase(String libelle);
}
