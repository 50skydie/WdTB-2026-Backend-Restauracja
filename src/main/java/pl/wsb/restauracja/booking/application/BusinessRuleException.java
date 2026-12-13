package pl.wsb.restauracja.booking.application;

// baza wyjątków złamanej reguły biznesowej: ApiErrors zamienia każdy z nich na 409
public abstract class BusinessRuleException extends RuntimeException {

    protected BusinessRuleException(String message) {
        super(message);
    }
}
