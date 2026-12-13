package pl.wsb.restauracja.booking.web;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.restauracja.booking.application.ReservationStatusService;
import pl.wsb.restauracja.booking.dto.ReservationResponseDTO;
import pl.wsb.restauracja.booking.dto.ReservationStatusChangeRequestDTO;
import pl.wsb.restauracja.seating.entity.TableZone;

import java.util.List;

// Osoba 3: wyszukiwanie po strefie i zmiana statusu
@RestController
@RequestMapping("/api/reservations")
public class ReservationStatusController {

    private final ReservationStatusService service;

    public ReservationStatusController(ReservationStatusService service) {
        this.service = service;
    }

    // GET /api/reservations/search?zone=TERRACE → rezerwacje w strefie, od najwcześniejszej
    @GetMapping("/search")
    public List<ReservationResponseDTO> byZone(@RequestParam TableZone zone) {
        return service.byZone(zone);
    }

    // PATCH /api/reservations/2/status  {"status": "CONFIRMED"} → 200; zła zmiana → 409
    @PatchMapping("/{id}/status")
    public ReservationResponseDTO changeStatus(@PathVariable Long id,
                                               @Valid @RequestBody ReservationStatusChangeRequestDTO request) {
        return service.changeStatus(id, request);
    }
}
