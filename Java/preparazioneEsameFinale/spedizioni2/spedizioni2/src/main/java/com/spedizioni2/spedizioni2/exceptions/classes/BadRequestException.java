package com.spedizioni2.spedizioni2.exceptions.classes;

public class BadRequestException extends RuntimeException{
    public BadRequestException(String msg) {
        super(msg);
    }
}
