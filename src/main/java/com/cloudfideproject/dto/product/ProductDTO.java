package com.cloudfideproject.dto.product;

import com.cloudfideproject.entity.Product;
import lombok.Getter;

@Getter
public class ProductDTO {
    private String productName;
    private String producerName;

    public ProductDTO(Product product) {
        this.productName = product.getProductName();
        this.producerName = product.getProducer().getProducerName();
    }
}
