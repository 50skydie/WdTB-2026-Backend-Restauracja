package pl.wsb.restauracja.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.restauracja.booking.dto.DishPopularityResponseDTO;
import pl.wsb.restauracja.booking.dto.ReservationResponseDTO;
import pl.wsb.restauracja.booking.repository.ReservationItemRepository;
import pl.wsb.restauracja.booking.repository.ReservationRepository;

import java.util.List;

// Osoba 2: jedna rezerwacja i raport P3
@Service
@Transactional(readOnly = true)
public class ReservationDetailsService {

    private final ReservationRepository reservations;
    private final ReservationItemRepository reservationItems;

    public ReservationDetailsService(ReservationRepository reservations, ReservationItemRepository reservationItems) {
        this.reservations = reservations;
        this.reservationItems = reservationItems;
    }

    // brak rezerwacji: ReservationNotFoundException → 404 (ApiErrors)
    public ReservationResponseDTO byId(Long id) {
        return reservations.findById(id)
                .map(ReservationResponseDTO::from)
                .orElseThrow(() -> new ReservationNotFoundException(id));
    }

    // pytanie inwestora P3 z LAB 04 (@Query … group by) wystawione jako raport
    public List<DishPopularityResponseDTO> mostOrderedDishes() {
        return reservationItems.mostOrderedDishes().stream().map(DishPopularityResponseDTO::from).toList();
    }
}
