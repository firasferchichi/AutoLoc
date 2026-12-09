package AutoLoc.dto;

import AutoLoc.domain.StatutReservation;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

// DTO de consultation : infos essentielles de la réservation, du client et du véhicule
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDto {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;

    // Client
    private String nomClient;
    private String prenomClient;

    // Véhicule
    private String marqueVehicule;
    private String modeleVehicule;
    private String immatriculationVehicule;
}
