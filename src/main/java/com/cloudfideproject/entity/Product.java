package com.cloudfideproject.entity;

import io.hypersistence.utils.hibernate.type.json.JsonType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Type;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Setter
@Getter
@Entity
public class Product {

    public Product() {}

    public Product(String productName, Producer producer, Map<String, Object> attributes) {
        this.productName = productName;
        this.producer = producer;
        this.attributes = attributes;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String productName;

    @Column(name = "created_at")
    private Date createdAt;

    // store attributes by json because amount of attributes is changing
    @Type(JsonType.class)
    @Column(columnDefinition = "json")
    private Map<String, Object> attributes = new HashMap<>();

    @ManyToOne
    @JoinColumn(name="producer_uuid")
    private Producer producer;
}
