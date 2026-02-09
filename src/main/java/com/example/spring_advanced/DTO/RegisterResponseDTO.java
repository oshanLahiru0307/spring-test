package com.example.spring_advanced.DTO;

public class RegisterResponseDTO {

    private String error;
    private String message;

    public RegisterResponseDTO() {
        // Default constructor
    }

    public RegisterResponseDTO(String error,String message) {
        this.error = error;
        this.message = message;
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
