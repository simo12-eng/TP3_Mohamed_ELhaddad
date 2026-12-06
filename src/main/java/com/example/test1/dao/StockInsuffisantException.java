package com.example.test1.dao;

public class StockInsuffisantException extends RuntimeException {
    public StockInsuffisantException() {
    }

    public StockInsuffisantException(String message) {
        super(message);
    }
}
