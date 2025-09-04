package com.microservice.payments.service;

import java.util.List;

import com.microservice.payments.model.Payment;


public interface PaymentService {

    public List<Payment> findAllByUserId(String userId);
    public Payment save(Payment payment);
}
