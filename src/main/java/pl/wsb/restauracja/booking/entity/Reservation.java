package pl.wsb.restauracja.booking.entity;

import jakarta.persistence.*;
import pl.wsb.restauracja.customer.entity.Customer;
import pl.wsb.restauracja.seating.entity.DiningTable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservation")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "reservation_code", nullable = false, unique = true, length = 12)
    private String reservationCode;

    @Column(name = "starts_at", nullable = false)
    private LocalDateTime startsAt;

    @Column(name = "party_size", nullable = false)
    private Integer partySize;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ReservationStatus status;

    @Column(name = "deposit", nullable = false, precision = 10, scale = 2)
    private BigDecimal deposit;

    @Column(name = "notes", length = 255)
    private String notes;

    protected Reservation() {
    }

    public Reservation(String reservationCode, LocalDateTime startsAt, Integer partySize,
                       ReservationStatus status, BigDecimal deposit, String notes, Customer customer, DiningTable diningTable) {
        this.reservationCode = reservationCode;
        this.startsAt = startsAt;
        this.partySize = partySize;
        this.status = status;
        this.deposit = deposit;
        this.notes = notes;
        this.customer = customer;
        this.diningTable = diningTable;
    }

    public Long getId() { return id; }
    public String getReservationCode() { return reservationCode; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public Integer getPartySize() { return partySize; }
    public ReservationStatus getStatus() { return status; }
    public BigDecimal getDeposit() { return deposit; }
    public String getNotes() { return notes; }
    public Customer getCustomer() {return customer; }
    public DiningTable getDiningTable() {return diningTable; }


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "dining_table_id", nullable = false)
    private DiningTable diningTable;

    public void changeStatus(ReservationStatus status) {
        this.status = status;
    }
}
