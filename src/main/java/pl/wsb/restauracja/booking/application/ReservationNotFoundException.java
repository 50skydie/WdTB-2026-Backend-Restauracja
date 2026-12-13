package pl.wsb.restauracja.booking.application;

public class ReservationNotFoundException extends NotFoundException {

    public ReservationNotFoundException(Long id) {
        super("Rezerwacja o id " + id + " nie istnieje");
    }
}
