package com.microservice.payments.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.payments.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, String> {

    List<Payment> findAllByUserId(String userId);
    List<Payment> findAllByPropertyId(String propertyId);
}
