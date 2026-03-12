package com.cloudfideproject.controller;

import com.cloudfideproject.dto.product.ProductDTO;
import com.cloudfideproject.dto.product.ProductDTOList;
import com.cloudfideproject.entity.Product;
import com.cloudfideproject.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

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

    @PostMapping("/products")
    public ResponseEntity createProduct(@RequestBody ProductDTO productDTO) {
        productService.saveDTOProduct(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/products/{uuid}")
    public ResponseEntity deleteProduct(@PathVariable UUID uuid) {
        productService.deleteProduct(uuid);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
