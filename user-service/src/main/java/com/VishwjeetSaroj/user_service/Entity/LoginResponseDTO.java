package com.VishwjeetSaroj.user_service.Entity;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
    String Jwt;
    Long userId;
}
