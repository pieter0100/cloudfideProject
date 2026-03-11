package com.cloudfideproject.dto.producer;


import com.cloudfideproject.entity.Producer;
import com.cloudfideproject.service.ProductService;
import lombok.Getter;

import java.util.List;

@Getter
public class ProducerDTO {
    private String producerName;


    public ProducerDTO(Producer producer) {
        this.producerName = producer.getProducerName();
    }
}
