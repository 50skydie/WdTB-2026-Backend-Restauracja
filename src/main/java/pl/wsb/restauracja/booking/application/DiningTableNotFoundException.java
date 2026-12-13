package pl.wsb.restauracja.booking.application;

public class DiningTableNotFoundException extends NotFoundException {

    public DiningTableNotFoundException(Long id) {
        super("Stolik o id " + id + " nie istnieje");
    }
}
