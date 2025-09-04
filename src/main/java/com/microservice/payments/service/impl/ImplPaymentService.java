package com.microservice.payments.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.payments.model.Payment;
import com.microservice.payments.repositories.PaymentRepository;
import com.microservice.payments.service.PaymentService;

@Service
public class ImplPaymentService implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public List<Payment> findAllByUserId(String userId) {
        
        return paymentRepository.findAllByUserId(userId);
    }

    @Override
    public Payment save(Payment payment) {

        System.out.println("DEBUG");
        return paymentRepository.save(payment);
    }
}

