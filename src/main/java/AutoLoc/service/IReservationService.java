package AutoLoc.service;

import AutoLoc.dto.ReservationResponseDto;

import java.util.List;

public interface IReservationService {
    List<ReservationResponseDto> afficherAllReservations();
    List<ReservationResponseDto> afficherReservationsByClient(Long idClient);
}
