package AutoLoc.dto;

import lombok.Getter;

// Projection DTO : les noms des paramètres du constructeur = noms des attributs de l'entité Agence
@Getter
public class AgenceDTO {
    private final String nom;
    private final String ville;
    private final String telephone;

    public AgenceDTO(String nom, String ville, String telephone) {
        this.nom = nom;
        this.ville = ville;
        this.telephone = telephone;
    }
}
