package vishwjeet.com.order_service.Entity;


import jakarta.persistence.*;
import lombok.*;
import vishwjeet.com.order_service.Module.OrderStatus;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long restaurantId;
    private Double amount;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

}
