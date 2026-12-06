package AutoLoc.repository;

import AutoLoc.domain.Agence;
import AutoLoc.dto.AgenceDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgenceRepository extends JpaRepository<Agence, Long>{

    // Partie 2 - Projection DTO : agences dont la ville commence par ... (insensible à la casse)
    List<AgenceDTO> findByVilleStartingWithIgnoreCase(String ville);
}
