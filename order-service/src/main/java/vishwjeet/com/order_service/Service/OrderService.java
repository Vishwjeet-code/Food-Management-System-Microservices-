package vishwjeet.com.order_service.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vishwjeet.com.order_service.Client.RestaurantClient;
import vishwjeet.com.order_service.Client.userClient;
import vishwjeet.com.order_service.Entity.Order;
import vishwjeet.com.order_service.Entity.OrderResponseDTO;
import vishwjeet.com.order_service.ExeptionHandler.OrderNotFoundException;
import vishwjeet.com.order_service.ExeptionHandler.RestaurantClosedException;
import vishwjeet.com.order_service.Module.OrderStatus;
import vishwjeet.com.order_service.Module.Restaurant;
import vishwjeet.com.order_service.Module.userDto;
import vishwjeet.com.order_service.Repository.OrderRepository;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;
    @Autowired
    private userClient userClient;
    @Autowired
    private RestaurantClient restaurantClient;


    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order placeOrder(Order order) {
        userClient.getUserById(order.getUserId());
        Restaurant restaurant = restaurantClient.
                getRestaurantById(order.getRestaurantId());
        if(!restaurant.isOpen()){
            throw new RestaurantClosedException("Restaurant is closed");
        }
         order.setStatus(OrderStatus.CREATED);

        return repository.save(order);
    }

    public List<Order> findByUserId(Long id) {return repository.findByUserId(id);
    }
    public List<Order> findByRestaurantId(Long restaurantId) {
        return repository.findByRestaurantId(restaurantId);
    }

    public Order updateStatus(Long id, OrderStatus status) {
        Order order = repository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("order not found"));

        validateStatusTransition(order.getStatus(), status);
        order.setStatus(status);
        return repository.save(order);
    }

    private void validateStatusTransition(OrderStatus olderStatus, OrderStatus newStatus) {

        if(olderStatus==OrderStatus.CREATED &&
                !(newStatus == OrderStatus.CONFIRMED || newStatus ==OrderStatus.CANCELLED)){
            throw  new RuntimeException("Invalid status transition");
        }
        if (olderStatus == OrderStatus.CONFIRMED && newStatus != OrderStatus.PREPARING){
            throw  new RuntimeException("Invalid status transition");
        }
    }

    public OrderResponseDTO findbyOrderId(Long orderId) {
        Order order = repository.findById(orderId)
                .orElseThrow(()-> new RuntimeException("there is no order by thie id "));
        userDto userDto = userClient.getUserById(order.getUserId());
        Restaurant restaurant = restaurantClient.getRestaurantById(order.getRestaurantId());
        return OrderResponseDTO.builder()
                .orderId(order.getId())
                .amount(order.getAmount())
                .restaurant(restaurant)
                .user(userDto)
                .status(order.getStatus())
                .build();
    }
}
