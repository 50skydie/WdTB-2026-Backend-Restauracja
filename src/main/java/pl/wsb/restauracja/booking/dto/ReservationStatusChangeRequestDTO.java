package pl.wsb.restauracja.booking.dto;

import jakarta.validation.constraints.NotNull;
import pl.wsb.restauracja.booking.entity.ReservationStatus;

public class ReservationStatusChangeRequestDTO {

    @NotNull
    private ReservationStatus status;

    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
}
