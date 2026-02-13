package com.example.spring_advanced.Controller;

import com.example.spring_advanced.DTO.ChangePasswordRequestDTO;
import com.example.spring_advanced.DTO.ForgotPasswordRequestDTO;
import com.example.spring_advanced.DTO.ResetPasswordRequestDTO;
import com.example.spring_advanced.Service.PasswordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PasswordController {

    private final PasswordService passwordService;

    public PasswordController(PasswordService passwordService) {
        this.passwordService = passwordService;
    }

    // POST /api/forgot-password – Send a password reset email (here we just return token for demo)
    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(@RequestBody ForgotPasswordRequestDTO request) {
        String result = passwordService.forgotPassword(request);
        return ResponseEntity.ok(result);
    }

    // POST /api/reset-password – Accept reset token and update password
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequestDTO request) {
        String result = passwordService.resetPassword(request);
        if (!"Password reset successful".equals(result)) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }

    // PUT /api/change-password – Update password after login
    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestBody ChangePasswordRequestDTO request) {
        String result = passwordService.changePassword(request);
        if (!"Password changed successfully".equals(result)) {
            return ResponseEntity.badRequest().body(result);
        }
        return ResponseEntity.ok(result);
    }
}

