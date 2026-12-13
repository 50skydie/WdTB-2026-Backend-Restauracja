package pl.wsb.restauracja.booking.application;

// baza wyjątków „nie znaleziono”: ApiErrors zamienia każdy z nich na 404
public abstract class NotFoundException extends RuntimeException {

    protected NotFoundException(String message) {
        super(message);
    }
}
