package com.spring.rubrica.rubrica.dto;

public class ErroreDTO {
    private String message;

    
    public ErroreDTO() {
    }

    public ErroreDTO(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
