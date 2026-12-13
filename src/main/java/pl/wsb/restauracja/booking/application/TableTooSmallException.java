package pl.wsb.restauracja.booking.application;

public class TableTooSmallException extends BusinessRuleException {

    public TableTooSmallException(Integer tableNumber, Integer seats, Integer partySize) {
        super("Stolik nr " + tableNumber + " ma " + seats + " miejsc, a rezerwacja jest na " + partySize + " osób");
    }
}
