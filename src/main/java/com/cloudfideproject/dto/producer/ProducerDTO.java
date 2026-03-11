package com.cloudfideproject.dto.producer;


import com.cloudfideproject.entity.Producer;
import lombok.Getter;


@Getter
public class ProducerDTO {
    private final String producerName;


    public ProducerDTO(Producer producer) {
        this.producerName = producer.getProducerName();
    }
}
