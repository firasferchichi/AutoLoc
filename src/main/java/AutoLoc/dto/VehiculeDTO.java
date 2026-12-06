package AutoLoc.dto;

import lombok.Getter;
import java.math.BigDecimal;

// Projection DTO : les noms des paramètres du constructeur = noms des attributs de l'entité Vehicle
@Getter
public class VehiculeDTO {
    private final String immatriculation;
    private final String marque;
    private final String modele;
    private final BigDecimal tarifJournalier;

    public VehiculeDTO(String immatriculation, String marque, String modele, BigDecimal tarifJournalier) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarifJournalier;
    }
}
