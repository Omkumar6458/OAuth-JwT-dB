package com.example.demo.Handler;

import java.io.IOException;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.demo.JWT.JwtUtil;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OAuthSuccessHandler
        implements AuthenticationSuccessHandler {

    private final JwtUtil jwtUtil;
    private final RestTemplate restTemplate;

    public OAuthSuccessHandler(
            JwtUtil jwtUtil,
            RestTemplate restTemplate) {
        this.jwtUtil = jwtUtil;
        this.restTemplate = restTemplate;
    }

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication) throws IOException {

        // OAuth token from Google
        OAuth2AuthenticationToken oauthToken =
            (OAuth2AuthenticationToken) authentication;

        // Extract email from Google profile
        String email =
            oauthToken.getPrincipal().getAttribute("email");

        // 🔥 CALL USER-SERVICE
        String role = restTemplate.getForObject(
            "http://localhost:8089/internal/users/role?email=" + email,
            String.class
        );

        // 🔥 CREATE JWT WITH ROLE
        String jwt = jwtUtil.generateToken(
            email,
            List.of(role)
        );

        // Send token to frontend
        response.setContentType("application/json");
        response.getWriter().write(
            "{\"token\":\"" + jwt + "\"}"
        );
    }

	
}
