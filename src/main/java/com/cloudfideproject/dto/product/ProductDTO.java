package com.cloudfideproject.dto.product;

import com.cloudfideproject.entity.Product;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class ProductDTO {
    private final String productName;
    private final String producerName;
    private final Map<String, Object> attributes;

    public ProductDTO(Product product) {
        this.productName = product.getProductName();
        this.producerName = product.getProducer().getProducerName();
        this.attributes = product.getAttributes();
    }
}
