package pl.wsb.restauracja.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.restauracja.booking.dto.NewReservationRequestDTO;
import pl.wsb.restauracja.booking.dto.ReservationResponseDTO;
import pl.wsb.restauracja.booking.entity.Reservation;
import pl.wsb.restauracja.booking.entity.ReservationStatus;
import pl.wsb.restauracja.booking.repository.ReservationRepository;
import pl.wsb.restauracja.customer.entity.Customer;
import pl.wsb.restauracja.customer.repository.CustomerRepository;
import pl.wsb.restauracja.seating.entity.DiningTable;
import pl.wsb.restauracja.seating.repository.DiningTableRepository;

import java.util.List;
import java.util.UUID;

// Osoba 1: lista rezerwacji i dodawanie
@Service
@Transactional(readOnly = true)
public class ReservationBookingService {

    private final ReservationRepository reservations;
    private final CustomerRepository customers;
    private final DiningTableRepository tables;

    public ReservationBookingService(ReservationRepository reservations, CustomerRepository customers,
                                     DiningTableRepository tables) {
        this.reservations = reservations;
        this.customers = customers;
        this.tables = tables;
    }

    public List<ReservationResponseDTO> all() {
        return reservations.findAll().stream().map(ReservationResponseDTO::from).toList();
    }

    // zapis, więc własne @Transactional (bez readOnly); DTO żądania → encja → zapis → DTO odpowiedzi
    @Transactional
    public ReservationResponseDTO book(NewReservationRequestDTO request) {
        Customer customer = customers.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException(request.getCustomerId()));
        DiningTable table = tables.findById(request.getDiningTableId())
                .orElseThrow(() -> new DiningTableNotFoundException(request.getDiningTableId()));
        // reguła biznesowa: nie więcej osób, niż stolik ma miejsc
        if (request.getPartySize() > table.getSeats()) {
            throw new TableTooSmallException(table.getTableNumber(), table.getSeats(), request.getPartySize());
        }
        Reservation reservation = new Reservation(newReservationCode(), request.getStartsAt(), request.getPartySize(),
                ReservationStatus.PENDING, request.getDeposit(), request.getNotes(), customer, table);
        return ReservationResponseDTO.from(reservations.save(reservation));
    }

    // kolumna reservation_code: unikalna, max 12 znaków, np. RES-1A2B3C4D
    private String newReservationCode() {
        return "RES-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
