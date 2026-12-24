package com.example.customer_management.exception;

public class DublicateCustomerException extends RuntimeException{

    public DublicateCustomerException(String message) {
        super(message);
    }
}
