package com.example.spring_advanced.Filter;

import com.example.spring_advanced.Entity.UserEntity;
import com.example.spring_advanced.Repo.UserRepo;
import com.example.spring_advanced.Service.JWT_Service;
import jakarta.annotation.Nonnull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWT_Filter extends OncePerRequestFilter {

    private final UserDetailsService userDetailsService;
    private final JWT_Service jwtService;
    private final UserRepo userRepo;

    public JWT_Filter(UserDetailsService userDetailsService, JWT_Service jwtService, UserRepo userRepo) {
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.userRepo = userRepo;
    }

    @Override
    protected void doFilterInternal(@Nonnull HttpServletRequest request, @Nonnull HttpServletResponse response, @Nonnull FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String username = null;
        String jwtToken = null;
        UserEntity userData = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwtToken = authHeader.substring(7);
            try {
                username = jwtService.getUserFromToken(jwtToken);
                userData = userRepo.findByUsername(username).orElse(null);
            } catch (Exception e) {
                System.out.println("error message: " + e.getMessage());
            }
        }

        if(userData == null) {
            filterChain.doFilter(request, response);
            return;
        }

        if(SecurityContextHolder.getContext().getAuthentication() == null) {
            filterChain.doFilter(request, response);
            return;
        }

        UserDetails userDetails = User.builder()
                        .username(userData.getUsername())
                        .password(userData.getPassword())
                        .build();

        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        token.setDetails(userDetails);
        SecurityContextHolder.getContext().setAuthentication(token);

        filterChain.doFilter(request, response);
    }
}
