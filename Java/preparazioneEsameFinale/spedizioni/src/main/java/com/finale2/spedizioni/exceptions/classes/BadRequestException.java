package com.finale2.spedizioni.exceptions.classes;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String msg) {
        super(msg);
    }
}
