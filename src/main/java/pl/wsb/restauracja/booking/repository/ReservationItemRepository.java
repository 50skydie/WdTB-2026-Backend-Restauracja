package pl.wsb.restauracja.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.restauracja.booking.entity.ReservationItem;

import java.util.List;

public interface ReservationItemRepository extends JpaRepository<ReservationItem, Long> {

    // P3: najczęściej zamawiane dania: łączna ilość i liczba zamówień, od największej ilości
    @Query("""
            select m.name as name, sum(i.quantity) as totalQuantity, count(i) as orders
            from ReservationItem i join i.menuItem m
            group by m.name
            order by sum(i.quantity) desc
            """)
    List<DishPopularity> mostOrderedDishes();
}
