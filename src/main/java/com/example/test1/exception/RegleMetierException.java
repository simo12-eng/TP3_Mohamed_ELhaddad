package com.example.test1.exception;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class RegleMetierException extends RuntimeException {

    public RegleMetierException(String message) {
        super(message);
    }
}