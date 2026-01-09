package vishwjeet.com.restaurant_service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vishwjeet.com.restaurant_service.Entity.Restaurant;
import vishwjeet.com.restaurant_service.Services.restaurantService;

import java.util.List;

@RequestMapping("/restaurants")
@RestController
public class restaurantController {

    @Autowired
    private restaurantService service;

    @GetMapping
    public ResponseEntity<List<Restaurant>> AllRestaurants(){
        return ResponseEntity.ok(service.getAll());
    }
    @PostMapping
    public ResponseEntity<Restaurant> creatRestaurant(@RequestBody Restaurant restaurant){
        return ResponseEntity.ok(service.createRestaurant(restaurant));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurantById(@PathVariable Long id){
        return  ResponseEntity.ok(service.findById(id));
    }
}
