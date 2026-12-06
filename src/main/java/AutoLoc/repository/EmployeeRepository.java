package AutoLoc.repository;

import AutoLoc.domain.Employee;
import AutoLoc.domain.RoleEmployee;
import AutoLoc.dto.EmployeeDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Partie 1 - Keywords : existsBy + association (Agence_Ville) + IgnoreCase
    boolean existsByAgence_VilleIgnoreCaseAndRole(String ville, RoleEmployee role);

    // Partie 2 - Projection DTO : employés d'une agence, triés par nom
    List<EmployeeDTO> findByAgence_IdAgenceOrderByNomAsc(Long idAgence);
}
