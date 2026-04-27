package com.ecommerce.app.config;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@Slf4j
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        //  Log incoming request (light logging)
        log.info("Incoming request: {} {}", request.getMethod(), path);

        // 🔓 Skip public endpoints
        if (path.startsWith("/users/login") ||
                path.startsWith("/users/register") ||
                path.startsWith("/swagger-ui") ||
                path.startsWith("/v3/api-docs")) {

            log.info("Skipping JWT validation for public endpoint: {}", path);
            filterChain.doFilter(request, response);
            return;

        }

        String authHeader = request.getHeader("Authorization");

        //  Missing or invalid header
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.warn("Missing or invalid Authorization header for path: {}", path);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Missing token");
            return;
        }

        String token = authHeader.substring(7);

        //  Invalid token
        if (!jwtUtil.validateToken(token)) {
            log.error("Invalid JWT token for path: {}", path);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid Token");
            return;
        }

        // Extract user details
        String email = jwtUtil.extractEmail(token);
        String role = jwtUtil.extractRole(token);

        log.info("JWT validated successfully for user: {} with role: {}", email, role);

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_" + role))
                );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Continue request
        filterChain.doFilter(request, response);
    }
}