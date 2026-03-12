package com.cloudfideproject.service;

import com.cloudfideproject.dto.product.ProductDTO;
import com.cloudfideproject.dto.product.ProductDTOList;
import com.cloudfideproject.entity.Producer;
import com.cloudfideproject.entity.Product;
import com.cloudfideproject.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final ProducerService producerService;

    public ProductService(ProductRepository productRepository, ProducerService producerService) {
        this.productRepository = productRepository;
        this.producerService = producerService;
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

    public ProductDTOList getProductDTOSByColor(String color) {
        List<Product> products = productRepository.findByColorInJson(color);

        List<ProductDTO> productDTOS = products.stream()
                .map(product -> new ProductDTO(product))
                .toList();

        return new ProductDTOList(productDTOS);
    }

    public Product saveDTOProduct(ProductDTO productDTO) {
        Producer producers = producerService.findProducerByProducerName(productDTO.getProducerName());

        Product product = new Product(productDTO.getProductName(), producers, productDTO.getAttributes());

        return productRepository.save(product);
    }

    public void deleteProduct(UUID uuid) {
        if (!productRepository.existsById(uuid)) {
            throw new EntityNotFoundException("Nie można usunąć. Produkt o ID " + uuid + " nie istnieje.");
        }

        productRepository.deleteById(uuid);
    }

    public void updateProduct(UUID uuid, ProductDTO productDTO) {
        Product product = productRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Product with id " + uuid + " not found"));

        product.setProductName(productDTO.getProductName());
        product.setProducer(producerService.findProducerByProducerName(productDTO.getProducerName()));
        product.setAttributes(productDTO.getAttributes());

        productRepository.save(product);
    }
}
