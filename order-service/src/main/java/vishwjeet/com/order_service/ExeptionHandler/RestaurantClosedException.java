package vishwjeet.com.order_service.ExeptionHandler;

public class RestaurantClosedException extends RuntimeException{
    public RestaurantClosedException(String message) {
        super(message);
    }
}
