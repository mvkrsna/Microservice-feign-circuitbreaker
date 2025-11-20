package com.techbud.order.exception;

public class OrderPersistingException extends RuntimeException {
    public OrderPersistingException(String message) {
        super(message);
    }
}
