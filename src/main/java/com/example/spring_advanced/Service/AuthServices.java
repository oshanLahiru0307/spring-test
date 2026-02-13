package com.example.spring_advanced.Service;

import com.example.spring_advanced.DTO.LoginRequestDTO;
import com.example.spring_advanced.DTO.LoginResponseDTO;
import com.example.spring_advanced.DTO.RegisterRequestDTO;
import com.example.spring_advanced.DTO.RegisterResponseDTO;
import com.example.spring_advanced.Entity.UserEntity;
import com.example.spring_advanced.Repo.UserRepo;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@Transactional
public class AuthServices {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JWT_Service jwtService;

    public AuthServices(UserRepo userRepo, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JWT_Service jwtService) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    //method for user login
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        String username = loginRequestDTO.getUsername();
        UserEntity user = userRepo.findByUsername(username).orElse(null);
        if (user == null) {
            return new LoginResponseDTO("", LocalDateTime.now(), "user not found", "Login failed for user: " + username);
        }

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
            );
        } catch (Exception e) {
            return new LoginResponseDTO("", LocalDateTime.now(), "invalid credentials", "Login failed for user: " + username);
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("username", username);
        String token = jwtService.getToken(claims, username);
        return new LoginResponseDTO(token, LocalDateTime.now(), null, "Login successful for user: " + username);
    }

    //method for user registration
    public RegisterResponseDTO register(RegisterRequestDTO registerRequestDTO) {
        UserEntity user = userRepo.findByUsername(registerRequestDTO.getUsername()).orElse(null);
        if (user != null) {
            return new RegisterResponseDTO("User already exists", "Registration failed for user: " + registerRequestDTO.getUsername());
        }

        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(registerRequestDTO.getUsername());
        userEntity.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        userRepo.save(userEntity);
        return new RegisterResponseDTO(null, "Registration successful for user: " + registerRequestDTO.getUsername());
    }

}
