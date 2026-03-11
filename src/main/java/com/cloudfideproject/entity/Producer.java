package com.cloudfideproject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
@Entity
public class Producer {
    public Producer() {}

    public Producer(String producerName) {
        this.producerName = producerName;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String producerName;

    @OneToMany(mappedBy = "producer")
    private List<Product> products;
}
