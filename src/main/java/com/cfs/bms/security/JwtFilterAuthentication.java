package com.cfs.bms.security;

import com.cfs.bms.service.CustomUserService;
import com.cfs.bms.util.Jwt;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.micrometer.common.lang.NonNull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtFilterAuthentication extends OncePerRequestFilter {

    private final Jwt jwtUtils;
    private final CustomUserService customUserService;
    // Implement your custom logic to authenticate and authorize the user using JWT here
    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
        // Add your custom logic to authenticate and authorize the user using JWT here
        String header = request.getHeader("Authorization");

        System.out.println("Header: " + header);
        String token = null;
        String email = null;

        if (header!= null && header.startsWith("Bearer ")) {
            token = header.substring(7);
            System.out.println("token: " + token);
            try {
                email = jwtUtils.extractUsername(token);
                System.out.println("Email: " + email);
            } catch (ExpiredJwtException e) {
                // Token is expired, email will remain null.
                // The request will proceed as unauthenticated.
                logger.warn("JWT token is expired: {}", new RuntimeException("Token expired"+ e.getMessage()));
            } catch (JwtException e) {
                // Other JWT-related exceptions (e.g., malformed token)
                logger.error("JWT token error: {}", new RuntimeException("Token expired"+ e.getMessage()));
            }
        }

        if(email!= null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = customUserService.loadUserByUsername(email);
            System.out.println("userDetails: " + userDetails.getUsername()+ " - " + userDetails.getPassword() + " - " + userDetails.getAuthorities()  );
            if(jwtUtils.validateToken(token, userDetails)) {
                // Set the authenticated user in the security context
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                System.out.println("user authenticated: " + usernamePasswordAuthenticationToken.isAuthenticated() + " - " + usernamePasswordAuthenticationToken.getPrincipal() + " - " + usernamePasswordAuthenticationToken.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            }
        }
        filterChain.doFilter(request, response);
    }

}
