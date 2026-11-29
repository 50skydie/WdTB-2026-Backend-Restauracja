package pl.wsb.restauracja.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ReservationItemRepositoryTest {

    @Autowired
    private ReservationItemRepository items;

    @Test
    @DisplayName("P3 Najczęściej zamawiane dania: łączna ilość i liczba zamówień, od największej ilości")
    void p3MostOrderedDishes() {
        List<DishPopularity> ranking = items.mostOrderedDishes();

        assertThat(ranking).extracting(DishPopularity::getName)
                .containsExactly("Tatar wołowy", "Stek z polędwicy", "Sernik");
        assertThat(ranking).extracting(DishPopularity::getTotalQuantity).containsExactly(4L, 2L, 1L);
        assertThat(ranking).extracting(DishPopularity::getOrders).containsExactly(1L, 1L, 1L);
    }
}
