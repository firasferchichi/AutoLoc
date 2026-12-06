package AutoLoc.dto;

import lombok.Getter;

// DTO JPQL : construit via "SELECT new AutoLoc.dto.VehicleInfoDTO(...)" (JOIN Vehicle -> Agence)
@Getter
public class VehicleInfoDTO {
    private final String immatriculation;
    private final String marque;
    private final String villeAgence;

    public VehicleInfoDTO(String immatriculation, String marque, String villeAgence) {
        this.immatriculation = immatriculation;
        this.marque = marque;
        this.villeAgence = villeAgence;
    }
}
