package com.microservice.payments.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy=GenerationType.UUID)
    private String id;
   
    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "property_id", nullable = false)
    private String propertyId;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String address;
    
    @Column(nullable = false)
    private String image;
    
    @Column(nullable = false)
    private Double price;

    @Column(name = "create_at", nullable = false, updatable = false)
    private LocalDateTime createAt = LocalDateTime.now();

    @Column(name = "update_at", nullable = false, updatable = true)
    private LocalDateTime updateAt = LocalDateTime.now();

}
