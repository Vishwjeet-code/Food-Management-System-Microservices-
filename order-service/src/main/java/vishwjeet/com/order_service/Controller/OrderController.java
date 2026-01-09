package vishwjeet.com.order_service.Controller;


import jakarta.ws.rs.Path;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vishwjeet.com.order_service.Entity.Order;
import vishwjeet.com.order_service.Entity.OrderResponseDTO;
import vishwjeet.com.order_service.Module.OrderStatus;
import vishwjeet.com.order_service.Service.OrderService;

import java.util.List;

@RequestMapping("/orders")
@RestController
public class OrderController {

    @Autowired
    private OrderService service;


    @GetMapping
    public ResponseEntity<List<Order>> GetAllOrders() {
        return ResponseEntity.ok(service.getAll());
    }

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Order order) {
        return ResponseEntity.ok(service.placeOrder(order));
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<List<Order>> orderByUser(@PathVariable Long id) {
        return ResponseEntity.ok(service.findByUserId(id));
    }
    @GetMapping("/restaurant/{restaurantId}")
    public List<Order> getOrdersByRestaurant(@PathVariable Long restaurantId) {
        return service.findByRestaurantId(restaurantId);
    }
    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {
        return service.updateStatus(id,status);
    }
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDTO>getOrderById(@PathVariable Long orderId){
        return ResponseEntity.ok(service.findbyOrderId(orderId));
    }


}
