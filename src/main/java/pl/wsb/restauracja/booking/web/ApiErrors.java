package pl.wsb.restauracja.booking.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.restauracja.booking.application.BusinessRuleException;
import pl.wsb.restauracja.booking.application.NotFoundException;

@RestControllerAdvice
public class ApiErrors {

    // ReservationNotFoundException, CustomerNotFoundException, DiningTableNotFoundException
    @ExceptionHandler(NotFoundException.class)
    public ProblemDetail notFound(NotFoundException e) {
        return problem(HttpStatus.NOT_FOUND, "Nie znaleziono", e);
    }

    // TableTooSmallException, InvalidStatusChangeException
    @ExceptionHandler(BusinessRuleException.class)
    public ProblemDetail conflict(BusinessRuleException e) {
        return problem(HttpStatus.CONFLICT, "Naruszona reguła biznesowa", e);
    }

    private static ProblemDetail problem(HttpStatus status, String title, RuntimeException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, e.getMessage());
        problem.setTitle(title);
        return problem;
    }
}
