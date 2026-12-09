package AutoLoc.repository;

import AutoLoc.domain.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Réservations d'un client (navigation Reservation -> Client)
    List<Reservation> findByClientIdClient(Long idClient);
}
