package vishwjeet.com.order_service.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vishwjeet.com.order_service.Entity.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByUserId(Long id);

    List<Order> findByRestaurantId(Long restaurantId);
}
