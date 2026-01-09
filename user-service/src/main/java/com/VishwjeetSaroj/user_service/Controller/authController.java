package com.VishwjeetSaroj.user_service.Controller;


import com.VishwjeetSaroj.user_service.Entity.LoginRequestDTO;
import com.VishwjeetSaroj.user_service.Entity.LoginResponseDTO;
import com.VishwjeetSaroj.user_service.Entity.SignupResponseDTO;
import com.VishwjeetSaroj.user_service.userService.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class authController {

    @Autowired
    private  userService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
        return ResponseEntity.ok(userService.login(loginRequestDTO));
    }

    @PostMapping("/Signup")
    public ResponseEntity<SignupResponseDTO> signup(@RequestBody LoginRequestDTO loginRequestDTO){

        return ResponseEntity.ok(userService.signup(loginRequestDTO));
    }
}
