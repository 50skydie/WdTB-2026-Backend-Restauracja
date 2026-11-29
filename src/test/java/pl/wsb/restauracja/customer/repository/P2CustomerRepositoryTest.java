package pl.wsb.restauracja.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.restauracja.booking.entity.ReservationStatus;
import pl.wsb.restauracja.customer.entity.Customer;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @DisplayName("P2 Klienci z rezerwacją o statusie NO_SHOW, każdy raz")
    void p2CustomersWithNoShow() {
        List<Customer> found = customers.withReservationStatus(ReservationStatus.NO_SHOW);

        assertThat(found).extracting(Customer::getLastName).containsExactly("Zieliński");
    }

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Klient z kilkoma rezerwacjami o tym samym statusie występuje raz")
    void p2CustomerListedOnce() {
        List<Customer> found = customers.withReservationStatus(ReservationStatus.CONFIRMED);

        assertThat(found).extracting(Customer::getLastName).containsExactly("Kowalska", "Wiśniewska");
    }
}
