package com.microservice.payments.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.payments.model.Payment;
import com.microservice.payments.service.PaymentService;

import com.microservice.payments.dtos.Payload;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/{user_id}")
    public ResponseEntity<Payload> savePayment(
        @PathVariable String user_id,
        @RequestBody Payment payment
    ) {
        payment.setUserId(user_id);

        Payload payload = Payload.builder()
            .message("Success")
            .data(paymentService.save(payment))
            .build();

        return new ResponseEntity<Payload>(
            payload,
            HttpStatus.CREATED
        );
    }

    @GetMapping("/{user_id}")
    public ResponseEntity<Payload> findAllPaymentFromUser(@PathVariable String user_id) {
       
        Payload payload = Payload.builder()
            .message("Success")
            .data(paymentService.findAllByUserId(user_id))
            .build();

        return ResponseEntity.ok(payload);
    }
}
