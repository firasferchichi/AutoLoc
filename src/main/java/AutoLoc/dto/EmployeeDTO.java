package AutoLoc.dto;

import AutoLoc.domain.RoleEmployee;
import lombok.Getter;

// Projection DTO : les noms des paramètres du constructeur = noms des attributs de l'entité Employee
@Getter
public class EmployeeDTO {
    private final String nom;
    private final String prenom;
    private final RoleEmployee role;

    public EmployeeDTO(String nom, String prenom, RoleEmployee role) {
        this.nom = nom;
        this.prenom = prenom;
        this.role = role;
    }
}
