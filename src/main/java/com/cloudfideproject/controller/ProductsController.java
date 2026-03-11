package com.cloudfideproject.controller;

import com.cloudfideproject.dto.product.ProductDTOList;
import com.cloudfideproject.service.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductsController {
    private final ProductService productService;

    public ProductsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public ProductDTOList products() {
        return productService.getProductDTOS();
    }
}
