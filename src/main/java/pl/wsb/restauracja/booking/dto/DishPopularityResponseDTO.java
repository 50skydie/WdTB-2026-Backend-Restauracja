package pl.wsb.restauracja.booking.dto;

import pl.wsb.restauracja.booking.repository.DishPopularity;

public class DishPopularityResponseDTO {

    private final String name;
    private final Long totalQuantity;
    private final long orders;

    public DishPopularityResponseDTO(String name, Long totalQuantity, long orders) {
        this.name = name;
        this.totalQuantity = totalQuantity;
        this.orders = orders;
    }

    public static DishPopularityResponseDTO from(DishPopularity p) {
        return new DishPopularityResponseDTO(p.getName(), p.getTotalQuantity(), p.getOrders());
    }

    public String getName() { return name; }
    public Long getTotalQuantity() { return totalQuantity; }
    public long getOrders() { return orders; }
}
