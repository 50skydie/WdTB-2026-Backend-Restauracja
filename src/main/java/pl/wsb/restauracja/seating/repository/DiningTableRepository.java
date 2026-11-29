package pl.wsb.restauracja.seating.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.restauracja.seating.entity.DiningTable;

public interface DiningTableRepository extends JpaRepository<DiningTable, Long> {
}
