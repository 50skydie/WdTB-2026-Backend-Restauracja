package pl.wsb.restauracja.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.restauracja.booking.entity.Reservation;
import pl.wsb.restauracja.seating.entity.TableZone;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByCustomer_LastName(String lastName);

    // P1: rezerwacje stolików w podanej strefie, od najwcześniejszego terminu
    List<Reservation> findByDiningTable_ZoneOrderByStartsAtAsc(TableZone zone);
}
