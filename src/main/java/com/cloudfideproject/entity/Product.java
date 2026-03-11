package com.cloudfideproject.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.util.UUID;

@Getter
@Entity
public class Product {

    public Product() {

    }

    public Product(String productName, Producer producer) {
        this.productName = productName;
        this.producer = producer;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String productName;

    @ManyToOne
    @JoinColumn(name="producer_uuid")
    private Producer producer;
}
