package com.example.spring_advanced.DTO;

public class ForgotPasswordRequestDTO {

    private String username;

    public ForgotPasswordRequestDTO() {
    }

    public ForgotPasswordRequestDTO(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

