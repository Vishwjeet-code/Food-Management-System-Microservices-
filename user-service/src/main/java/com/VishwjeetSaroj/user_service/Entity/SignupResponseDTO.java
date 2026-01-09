package com.VishwjeetSaroj.user_service.Entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
public class SignupResponseDTO {
   private Long UserId;
   private String userName;
}
