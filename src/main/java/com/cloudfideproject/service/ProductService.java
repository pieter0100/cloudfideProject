package com.cloudfideproject.service;

import com.cloudfideproject.dto.product.ProductDTO;
import com.cloudfideproject.dto.product.ProductDTOList;
import com.cloudfideproject.entity.Product;
import com.cloudfideproject.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product saveProduct(Product product) {
        try {
            return productRepository.save(product);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public List<Product> findAllProducts() {
        try {
            return productRepository.findAll();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public ProductDTOList getProductDTOS() {
        List<Product> products = findAllProducts();

        List<ProductDTO> productDTOS = products.stream()
                .map(product -> new ProductDTO(product))
                .toList();

        return new ProductDTOList(productDTOS);
    }
}
