package pl.wsb.restauracja.booking.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class NewReservationRequestDTO {

    @NotNull
    private Long customerId;

    @NotNull
    private Long diningTableId;

    @NotNull
    @Future
    private LocalDateTime startsAt;

    @NotNull
    @Positive
    @Max(20)
    private Integer partySize;

    @NotNull
    @PositiveOrZero
    private BigDecimal deposit;

    @Size(max = 255)
    private String notes;

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public Long getDiningTableId() { return diningTableId; }
    public void setDiningTableId(Long diningTableId) { this.diningTableId = diningTableId; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public void setStartsAt(LocalDateTime startsAt) { this.startsAt = startsAt; }
    public Integer getPartySize() { return partySize; }
    public void setPartySize(Integer partySize) { this.partySize = partySize; }
    public BigDecimal getDeposit() { return deposit; }
    public void setDeposit(BigDecimal deposit) { this.deposit = deposit; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
