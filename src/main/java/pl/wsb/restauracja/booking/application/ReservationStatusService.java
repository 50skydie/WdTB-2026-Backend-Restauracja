package pl.wsb.restauracja.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.restauracja.booking.dto.ReservationResponseDTO;
import pl.wsb.restauracja.booking.dto.ReservationStatusChangeRequestDTO;
import pl.wsb.restauracja.booking.entity.Reservation;
import pl.wsb.restauracja.booking.entity.ReservationStatus;
import pl.wsb.restauracja.booking.repository.ReservationRepository;
import pl.wsb.restauracja.seating.entity.TableZone;

import java.util.List;

// Osoba 3: wyszukiwanie po strefie i zmiana statusu
@Service
@Transactional(readOnly = true)
public class ReservationStatusService {

    private final ReservationRepository reservations;

    public ReservationStatusService(ReservationRepository reservations) {
        this.reservations = reservations;
    }

    // pytanie P1 z LAB 04 wystawione jako wyszukiwanie
    public List<ReservationResponseDTO> byZone(TableZone zone) {
        return reservations.findByDiningTable_ZoneOrderByStartsAtAsc(zone).stream()
                .map(ReservationResponseDTO::from).toList();
    }

    // zapis: encja pobrana w transakcji jest „zarządzana”, więc zmiana pola zapisze się przy końcu transakcji (bez save)
    @Transactional
    public ReservationResponseDTO changeStatus(Long id, ReservationStatusChangeRequestDTO request) {
        Reservation reservation = reservations.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));
        ReservationStatus current = reservation.getStatus();
        ReservationStatus next = request.getStatus();
        if (!isAllowed(current, next)) {
            throw new InvalidStatusChangeException(reservation.getReservationCode(), current, next);
        }
        reservation.changeStatus(next);
        return ReservationResponseDTO.from(reservation);
    }

    // reguła biznesowa: dozwolone przejścia statusu
    private static boolean isAllowed(ReservationStatus current, ReservationStatus next) {
        return switch (current) {
            case PENDING -> next == ReservationStatus.CONFIRMED || next == ReservationStatus.CANCELLED;
            case CONFIRMED -> next == ReservationStatus.COMPLETED || next == ReservationStatus.CANCELLED
                    || next == ReservationStatus.NO_SHOW;
            case COMPLETED, CANCELLED, NO_SHOW -> false;
        };
    }
}
