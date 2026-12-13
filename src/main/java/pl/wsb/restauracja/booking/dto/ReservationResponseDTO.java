package pl.wsb.restauracja.booking.dto;

import pl.wsb.restauracja.booking.entity.Reservation;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ReservationResponseDTO {

    private final Long id;
    private final String reservationCode;
    private final LocalDateTime startsAt;
    private final Integer partySize;
    private final String status;
    private final BigDecimal deposit;
    private final String notes;
    private final Long customerId;
    private final String customerName;
    private final Integer tableNumber;
    private final String zone;

    public ReservationResponseDTO(Long id, String reservationCode, LocalDateTime startsAt, Integer partySize,
                                  String status, BigDecimal deposit, String notes, Long customerId,
                                  String customerName, Integer tableNumber, String zone) {
        this.id = id;
        this.reservationCode = reservationCode;
        this.startsAt = startsAt;
        this.partySize = partySize;
        this.status = status;
        this.deposit = deposit;
        this.notes = notes;
        this.customerId = customerId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.zone = zone;
    }

    // mapowanie encja → DTO w jednym miejscu; wołane w serwisie (wewnątrz transakcji, bo relacje są LAZY)
    public static ReservationResponseDTO from(Reservation r) {
        return new ReservationResponseDTO(
                r.getId(),
                r.getReservationCode(),
                r.getStartsAt(),
                r.getPartySize(),
                r.getStatus().name(),
                r.getDeposit(),
                r.getNotes(),
                r.getCustomer().getId(),
                r.getCustomer().getFirstName() + " " + r.getCustomer().getLastName(),
                r.getDiningTable().getTableNumber(),
                r.getDiningTable().getZone().name());
    }

    public Long getId() { return id; }
    public String getReservationCode() { return reservationCode; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public Integer getPartySize() { return partySize; }
    public String getStatus() { return status; }
    public BigDecimal getDeposit() { return deposit; }
    public String getNotes() { return notes; }
    public Long getCustomerId() { return customerId; }
    public String getCustomerName() { return customerName; }
    public Integer getTableNumber() { return tableNumber; }
    public String getZone() { return zone; }
}
