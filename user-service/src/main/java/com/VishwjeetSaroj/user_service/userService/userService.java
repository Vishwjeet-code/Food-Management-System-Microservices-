package com.VishwjeetSaroj.user_service.userService;


import com.VishwjeetSaroj.user_service.Entity.LoginRequestDTO;
import com.VishwjeetSaroj.user_service.Entity.LoginResponseDTO;
import com.VishwjeetSaroj.user_service.Entity.SignupResponseDTO;
import com.VishwjeetSaroj.user_service.Entity.User;
import com.VishwjeetSaroj.user_service.Security.CoustomeUserServiceDetails;
import com.VishwjeetSaroj.user_service.utility.JwtUtil;
import com.VishwjeetSaroj.user_service.userRepository.userRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.beans.Encoder;

@Service
@RequiredArgsConstructor
public class userService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final userRepository userRepository;
    private  final PasswordEncoder passwordEncoder;


    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken
                        (loginRequestDTO.getUserName(), loginRequestDTO.getPassword()));
        User user = (User) authentication.getPrincipal();
        String Token = jwtUtil.genrateToken(user);
        LoginResponseDTO DTO = new LoginResponseDTO(Token, user.getId());
        return DTO;
    }

    public SignupResponseDTO signup(LoginRequestDTO SignupRequestDTO) {
        User user = userRepository.findByUserName(SignupRequestDTO.getUserName());
        if(user != null) throw new IllegalArgumentException("user Alredy exists");
        User user1 = userRepository.save(User.builder()
                .userName(SignupRequestDTO.getUserName())
                .password(passwordEncoder.encode(SignupRequestDTO.getPassword()))
                .build());
        return new SignupResponseDTO(user1.getId(), user1.getUsername());
    }

    public SignupResponseDTO findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(()->new RuntimeException("there is no user in database by this id"));
        return SignupResponseDTO.builder()
                .UserId(user.getId())
                .userName(user.getUsername()).build();
    }
}