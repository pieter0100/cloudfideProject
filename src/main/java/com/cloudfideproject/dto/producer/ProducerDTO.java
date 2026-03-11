package com.cloudfideproject.dto.producer;


import com.cloudfideproject.dto.product.ProductDTO;
import com.cloudfideproject.entity.Producer;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor
@Setter
@Getter
public class ProducerDTO {
    private String producerName;
    private List<ProductDTO> productsList;

    public ProducerDTO(Producer producer) {
        this.producerName = producer.getProducerName();
        this.productsList = producer.getProducts().stream().map(product -> new ProductDTO(product)).collect(Collectors.toList());
    }
}
