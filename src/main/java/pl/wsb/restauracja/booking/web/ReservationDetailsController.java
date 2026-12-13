package pl.wsb.restauracja.booking.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.restauracja.booking.application.ReservationDetailsService;
import pl.wsb.restauracja.booking.dto.DishPopularityResponseDTO;
import pl.wsb.restauracja.booking.dto.ReservationResponseDTO;

import java.util.List;

// Osoba 2: jedna rezerwacja i raport P3
@RestController
@RequestMapping("/api/reservations")
public class ReservationDetailsController {

    private final ReservationDetailsService service;

    public ReservationDetailsController(ReservationDetailsService service) {
        this.service = service;
    }

    // GET /api/reservations/1 → 200; nieistniejące id → 404
    @GetMapping("/{id}")
    public ReservationResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // GET /api/reservations/reports/most-ordered-dishes → raport P3
    @GetMapping("/reports/most-ordered-dishes")
    public List<DishPopularityResponseDTO> mostOrderedDishes() {
        return service.mostOrderedDishes();
    }
}
