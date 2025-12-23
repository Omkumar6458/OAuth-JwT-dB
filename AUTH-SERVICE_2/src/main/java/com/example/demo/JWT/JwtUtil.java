package com.example.demo.JWT;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private static final String SECRET =
        "my-secret-key-my-secret-key-my-secret-key";

    // CREATE TOKEN
    public String generateToken(String email, List<String> roles) {

        return Jwts.builder()
            .setSubject(email)              // user identity
            .claim("roles", roles)          // roles stored in token
            .setIssuedAt(new Date())        // issued time
            .setExpiration(
                new Date(System.currentTimeMillis() + 86400000)
            )                               // 1 day expiry
            .signWith(
                Keys.hmacShaKeyFor(SECRET.getBytes())
            )                               // token signature
            .compact();
    }

    // READ USERNAME
    public String extractUsername(String token) {

        return Jwts.parserBuilder()
            .setSigningKey(SECRET.getBytes())
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
    }

    // READ ROLES
    /*
    public List<String> extractRoles(String token) {

        return Jwts.parserBuilder()
            .setSigningKey(SECRET.getBytes())
            .build()
            .parseClaimsJws(token)
            .getBody()
            .get("roles", List.class);
    }
    
    
    */
    
    
    
    //READ ROLE ------------------
    public List<String> extractRoles(String token) {

        Object roles = Jwts.parserBuilder()
            .setSigningKey(SECRET.getBytes())
            .build()
            .parseClaimsJws(token)
            .getBody()
            .get("roles");

        return ((List<?>) roles)
                .stream()
                .map(Object::toString)
                .toList();
    }

    
    
    
    
    
    
    
    
    
    
}
