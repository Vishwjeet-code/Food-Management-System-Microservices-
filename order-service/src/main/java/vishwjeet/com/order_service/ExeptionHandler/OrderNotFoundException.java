package vishwjeet.com.order_service.ExeptionHandler;

public class OrderNotFoundException extends RuntimeException{

    public OrderNotFoundException(String message) {
        super(message);
    }
}
