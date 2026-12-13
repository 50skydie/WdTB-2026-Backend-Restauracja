package pl.wsb.restauracja.booking.application;

import pl.wsb.restauracja.booking.entity.ReservationStatus;

public class InvalidStatusChangeException extends BusinessRuleException {

    public InvalidStatusChangeException(String reservationCode, ReservationStatus from, ReservationStatus to) {
        super("Rezerwacji " + reservationCode + " nie można zmienić ze statusu " + from + " na " + to);
    }
}
