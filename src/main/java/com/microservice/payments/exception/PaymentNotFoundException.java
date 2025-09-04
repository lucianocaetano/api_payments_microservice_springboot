package com.microservice.payments.exception;

public class PaymentNotFoundException extends RuntimeException {
    public PaymentNotFoundException() {
        super("Pay not found");
    }
}
