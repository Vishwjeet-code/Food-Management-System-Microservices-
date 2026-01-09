package com.VishwjeetSaroj.user_service.Controller;


import com.VishwjeetSaroj.user_service.Entity.SignupResponseDTO;
import com.VishwjeetSaroj.user_service.userService.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class userController {

    @Autowired
    private userService userService;

    @GetMapping("/{id}")
    public ResponseEntity<SignupResponseDTO> GetUserById(@PathVariable Long id){
        return ResponseEntity.ok(userService.findById(id));
    }
}
