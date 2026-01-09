package com.VishwjeetSaroj.api_gateway.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class JwtUtil {


    @Value("${jwt.secret}")
    private String secret;

    public String extractUsername(String Token){
        return Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                        .build()
                .parseClaimsJws(Token)
                .getBody()
                .getSubject();
    }


}
