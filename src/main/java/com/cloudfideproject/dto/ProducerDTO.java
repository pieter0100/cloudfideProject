package com.cloudfideproject.dto;


import com.cloudfideproject.entity.Producer;
import lombok.Getter;

@Getter
public class ProducerDTO {
    private String producerName;

    public ProducerDTO(Producer producer) {
        this.producerName = producer.getProducerName();
    }
}
