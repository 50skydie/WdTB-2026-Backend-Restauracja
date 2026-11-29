package pl.wsb.restauracja.menu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.restauracja.menu.entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
}
