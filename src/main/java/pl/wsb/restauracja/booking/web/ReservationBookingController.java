package pl.wsb.restauracja.booking.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.restauracja.booking.application.ReservationBookingService;
import pl.wsb.restauracja.booking.dto.NewReservationRequestDTO;
import pl.wsb.restauracja.booking.dto.ReservationResponseDTO;

import java.net.URI;
import java.util.List;

// Osoba 1: lista rezerwacji i dodawanie
@RestController
@RequestMapping("/api/reservations")
public class ReservationBookingController {

    private final ReservationBookingService service;

    public ReservationBookingController(ReservationBookingService service) {
        this.service = service;
    }

    // GET /api/reservations → 200 i lista
    @GetMapping
    public List<ReservationResponseDTO> all() {
        return service.all();
    }

    // POST /api/reservations → 201 + nagłówek Location; 400 przy złych danych (walidacja @Valid)
    @PostMapping
    public ResponseEntity<ReservationResponseDTO> book(@Valid @RequestBody NewReservationRequestDTO request) {
        ReservationResponseDTO saved = service.book(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }
}
