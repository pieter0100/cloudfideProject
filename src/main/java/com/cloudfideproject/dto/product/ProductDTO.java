package com.cloudfideproject.dto.product;

import com.cloudfideproject.entity.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Setter
@Getter
@NoArgsConstructor
public class ProductDTO {
    private String productName;
    private String producerName;
    private Map<String, Object> attributes;

    public ProductDTO(Product product) {
        this.productName = product.getProductName();
        this.producerName = product.getProducer().getProducerName();
        this.attributes = product.getAttributes();
    }
}
