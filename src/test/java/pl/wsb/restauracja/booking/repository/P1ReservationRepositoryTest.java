package pl.wsb.restauracja.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.restauracja.booking.entity.Reservation;
import pl.wsb.restauracja.seating.entity.TableZone;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Rezerwacje stolików w podanej strefie (TERRACE), od najwcześniejszego terminu")
    void p1ReservationsInZone() {
        List<Reservation> found = reservations.findByDiningTable_ZoneOrderByStartsAtAsc(TableZone.TERRACE);

        assertThat(found).extracting(Reservation::getReservationCode)
                .containsExactly("RES-P1-001", "RES-2026-004");
    }
}
