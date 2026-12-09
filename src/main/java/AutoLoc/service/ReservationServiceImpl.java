package AutoLoc.service;

import AutoLoc.dto.ReservationResponseDto;
import AutoLoc.mapper.ReservationMapper;
import AutoLoc.repository.ReservationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
@Transactional(readOnly = true) // charge client et véhicule (LAZY) pendant le mapping
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public List<ReservationResponseDto> afficherAllReservations() {
        return reservationMapper.toResponseDtoList(reservationRepository.findAll());
    }

    @Override
    public List<ReservationResponseDto> afficherReservationsByClient(Long idClient) {
        return reservationMapper.toResponseDtoList(reservationRepository.findByClientIdClient(idClient));
    }
}
