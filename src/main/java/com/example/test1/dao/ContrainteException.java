package com.example.test1.dao;

public class ContrainteException extends RuntimeException {
    public ContrainteException(String message) {
        super(message);
    }

    public ContrainteException(String message, Throwable cause) {
        super(message, cause);
    }
}
