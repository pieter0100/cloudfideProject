package com.cloudfideproject.service;

import com.cloudfideproject.dto.product.ProductDTO;
import com.cloudfideproject.dto.product.ProductDTOList;
import com.cloudfideproject.entity.Producer;
import com.cloudfideproject.entity.Product;
import com.cloudfideproject.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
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

    public Product saveDTOProduct(ProductDTO productDTO) {
        List<Producer> producers = producerService.findProducerByProducerName(productDTO.getProducerName());

        // for this small project I assume that producers names are unique so list will return only one producer
        Product product = new Product(productDTO.getProductName(), producers.get(0), productDTO.getAttributes());

        return productRepository.save(product);
    }

    public void deleteProduct(UUID uuid) {
        try{
            productRepository.deleteById(uuid);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
