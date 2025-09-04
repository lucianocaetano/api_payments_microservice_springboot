package com.microservice.payments.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.microservice.payments.dtos.Payload;

@ControllerAdvice
public class GenericControllerAdvice {

    @ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<Payload> handlePaymentNotFoundException(RuntimeException e) {
   
        Payload payload = Payload.builder()
            .message("Ops, something went wrong")
            .errors(new String[] {"Payment not found"})
            .build();

        return new ResponseEntity<Payload>(
            payload,
            HttpStatus.NOT_FOUND
        );
    }
    
}
