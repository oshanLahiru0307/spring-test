package com.example.spring_advanced.Service;

import com.example.spring_advanced.DTO.ChangePasswordRequestDTO;
import com.example.spring_advanced.DTO.ForgotPasswordRequestDTO;
import com.example.spring_advanced.DTO.ResetPasswordRequestDTO;
import com.example.spring_advanced.Entity.PasswordResetTokenEntity;
import com.example.spring_advanced.Entity.UserEntity;
import com.example.spring_advanced.Repo.PasswordResetTokenRepo;
import com.example.spring_advanced.Repo.UserRepo;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PasswordService {

    private final UserRepo userRepo;
    private final PasswordResetTokenRepo passwordResetTokenRepo;
    private final PasswordEncoder passwordEncoder;

    public PasswordService(UserRepo userRepo, PasswordResetTokenRepo passwordResetTokenRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordResetTokenRepo = passwordResetTokenRepo;
        this.passwordEncoder = passwordEncoder;
    }

    // POST /api/forgot-password
    public String forgotPassword(ForgotPasswordRequestDTO request) {
        UserEntity user = userRepo.findByUsername(request.getUsername()).orElse(null);
        if (user == null) {
            // In real apps, return generic message to avoid username enumeration.
            return "User not found";
        }

        String token = UUID.randomUUID().toString();
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(15);

        PasswordResetTokenEntity resetToken = new PasswordResetTokenEntity(user.getUsername(), token, expiresAt);
        passwordResetTokenRepo.save(resetToken);

        // For this demo, we just return the token. In real life you would send an email.
        return token;
    }

    // POST /api/reset-password
    public String resetPassword(ResetPasswordRequestDTO request) {
        PasswordResetTokenEntity resetToken = passwordResetTokenRepo.findByToken(request.getToken()).orElse(null);
        if (resetToken == null) {
            return "Invalid token";
        }

        if (resetToken.getExpiresAt().isBefore(LocalDateTime.now())) {
            passwordResetTokenRepo.deleteByToken(request.getToken());
            return "Token expired";
        }

        UserEntity user = userRepo.findByUsername(resetToken.getUsername()).orElse(null);
        if (user == null) {
            return "User not found";
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepo.save(user);
        passwordResetTokenRepo.deleteByToken(request.getToken());

        return "Password reset successful";
    }

    // PUT /api/change-password (user must be logged in)
    public String changePassword(ChangePasswordRequestDTO request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return "User is not authenticated";
        }

        String username = authentication.getName();
        UserEntity user = userRepo.findByUsername(username).orElse(null);
        if (user == null) {
            return "User not found";
        }

        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            return "Current password is incorrect";
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepo.save(user);

        return "Password changed successfully";
    }
}

