package com.example.spring_advanced.DTO;

import java.time.LocalDateTime;

public class LoginResponseDTO {

    private String token;
    private LocalDateTime dateTime;
    private String error;
    private String message;

    public LoginResponseDTO(String token, LocalDateTime dateTime, String error, String message) {
        this.token = token;
        this.dateTime = dateTime;
        this.error = error;
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
