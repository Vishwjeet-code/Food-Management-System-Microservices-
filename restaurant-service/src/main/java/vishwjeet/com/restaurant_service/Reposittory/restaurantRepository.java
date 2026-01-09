package vishwjeet.com.restaurant_service.Reposittory;

import org.springframework.data.jpa.repository.JpaRepository;
import vishwjeet.com.restaurant_service.Entity.Restaurant;

public interface restaurantRepository extends JpaRepository<Restaurant,Long> {
}
