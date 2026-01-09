package vishwjeet.com.restaurant_service.Services;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vishwjeet.com.restaurant_service.Entity.Restaurant;
import vishwjeet.com.restaurant_service.Reposittory.restaurantRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class restaurantService {

    @Autowired
    private final restaurantRepository repository;

    public List<Restaurant> getAll() {
        return repository.findAll();
    }

    public Restaurant createRestaurant(Restaurant restaurant) {
        Restaurant restaurant1 = Restaurant.builder()
                .name(restaurant.getName())
                .location(restaurant.getLocation())
                .open(restaurant.isOpen())
                .build();
        repository.save(restaurant1);
        return restaurant1;
    }

    public Restaurant findById(Long id) {
        Restaurant restaurant = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("there is no Rastarant by this id "));

        return restaurant;
    }
}
