package AutoLoc.controller;

import AutoLoc.dto.ReservationResponseDto;
import AutoLoc.service.IReservationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/reservations")
public class ReservationController {

    private final IReservationService reservationService;

    // GET /api/reservations : toutes les réservations
    @GetMapping
    public List<ReservationResponseDto> afficherAllReservations() {
        return reservationService.afficherAllReservations();
    }

    // GET /api/reservations/client/{idClient} : réservations d'un client
    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> afficherReservationsByClient(@PathVariable Long idClient) {
        return reservationService.afficherReservationsByClient(idClient);
    }
}
