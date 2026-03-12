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
    public ResponseEntity products() {
        return ResponseEntity.status(HttpStatus.OK).body(productService.getProductDTOS());
    }

    @GetMapping("/products/search")
    public ResponseEntity productsByColorAndMaxPrice(@RequestParam String color) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.getProductDTOSByColor(color));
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

    @PutMapping("/products/{uuid}")
    public ResponseEntity updateProduct(@PathVariable UUID uuid, @RequestBody ProductDTO productDTO) {
        productService.updateProduct(uuid, productDTO);
        return ResponseEntity.noContent().build();
    }
}
