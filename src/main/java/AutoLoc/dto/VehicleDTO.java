package AutoLoc.dto;

import AutoLoc.domain.CategorieVehicle;
import AutoLoc.domain.StatutVehicle;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

// DTO : données exposées / reçues par l'API (sans id ni relations)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDTO {
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicle categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicle statut;
}
