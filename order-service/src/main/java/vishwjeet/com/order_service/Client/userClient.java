package vishwjeet.com.order_service.Client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import vishwjeet.com.order_service.Module.userDto;

@FeignClient(name = "user-service")
public interface userClient {

    @GetMapping("/users/{id}")
    userDto getUserById(@PathVariable Long id);
}
