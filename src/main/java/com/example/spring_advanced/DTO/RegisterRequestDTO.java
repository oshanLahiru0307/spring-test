package com.example.spring_advanced.DTO;

import org.springframework.data.annotation.Id;

public class RegisterRequestDTO {

    private String id;
    private String username;
    private String password;

    public RegisterRequestDTO() {
        // Default constructor
    }

    public RegisterRequestDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
