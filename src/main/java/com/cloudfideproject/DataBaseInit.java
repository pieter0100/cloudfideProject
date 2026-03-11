package com.cloudfideproject;

import com.cloudfideproject.entity.Producer;
import com.cloudfideproject.entity.Product;
import com.cloudfideproject.repository.ProducerRepository;
import com.cloudfideproject.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataBaseInit implements CommandLineRunner {
    private final ProducerRepository producerRepository;
    private final ProductRepository productRepository;

    public DataBaseInit(ProducerRepository producerRepository, ProductRepository productRepository) {
        this.producerRepository = producerRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.printf("Inserting into producer and product table\n");

        Producer producer;
        for (int i = 0; i < 5; i++) {
            producer = new Producer("producer " + i);
            try {
                producerRepository.save(producer);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

            try {
                productRepository.save(new Product("product " + i, producer));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }

    }
}
