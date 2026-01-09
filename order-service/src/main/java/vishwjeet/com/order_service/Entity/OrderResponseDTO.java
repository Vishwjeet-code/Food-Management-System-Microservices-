package vishwjeet.com.order_service.Entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import vishwjeet.com.order_service.Module.OrderStatus;
import vishwjeet.com.order_service.Module.Restaurant;
import vishwjeet.com.order_service.Module.userDto;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponseDTO {
    private Long orderId;
    private OrderStatus status;
    private Double amount;
    private userDto user;
    private Restaurant restaurant;
}
