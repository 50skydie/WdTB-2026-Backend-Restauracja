package pl.wsb.restauracja.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.restauracja.booking.entity.ReservationStatus;
import pl.wsb.restauracja.customer.entity.Customer;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // P2: klienci z co najmniej jedną rezerwacją o podanym statusie, każdy raz
    @Query("""
            select distinct c
            from Reservation r join r.customer c
            where r.status = :status
            order by c.lastName
            """)
    List<Customer> withReservationStatus(@Param("status") ReservationStatus status);
}
