package pl.wsb.restauracja.booking.application;

public class CustomerNotFoundException extends NotFoundException {

    public CustomerNotFoundException(Long id) {
        super("Klient o id " + id + " nie istnieje");
    }
}
