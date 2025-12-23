package com.example.demo.Filter;

import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.JWT.JwtUtil;


import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        String header =
            request.getHeader("Authorization");

        // Check Bearer token
        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            // Extract data from JWT
            String email = jwtUtil.extractUsername(token);
            List<String> roles = jwtUtil.extractRoles(token);

            var authorities = roles.stream()
                .map(SimpleGrantedAuthority::new)
                .toList();

            // Set auth into SecurityContext
            UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                    email, null, authorities
                );

            SecurityContextHolder
                .getContext()
                .setAuthentication(auth);
        }

        chain.doFilter(request, response);
    }
}
