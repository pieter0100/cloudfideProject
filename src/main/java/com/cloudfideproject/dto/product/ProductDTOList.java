package com.cloudfideproject.dto.product;

import lombok.Getter;

import java.util.List;

@Getter
public class ProductDTOList {
    private List<ProductDTO> productList;

    public ProductDTOList(List<ProductDTO> productDTOList) {
        this.productList = productDTOList;
    }
}
