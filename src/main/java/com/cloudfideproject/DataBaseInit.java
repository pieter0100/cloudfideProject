package com.cloudfideproject;

import com.cloudfideproject.entity.Producer;
import com.cloudfideproject.entity.Product;
import com.cloudfideproject.repository.ProducerRepository;
import com.cloudfideproject.repository.ProductRepository;
import net.datafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;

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
        System.out.printf("Inserting into producer and products table\n");

        Random random = new Random(10);
        Faker faker = new Faker(new Locale("en"), random);

        // 100 producers
        for (int i = 0; i < 100; i++) {
            Producer fakeProducer = new Producer(faker.company().name());

            producerRepository.save(fakeProducer);

            // add 0-5 products with 3-11 attributes
            for (int j = 0; j < random.nextInt(5); j++) {
                String fakeProductName = faker.commerce().productName();

                Map<String, Object> attributes = new HashMap<>();

                // standard attributes
                attributes.put("color", faker.color().name());
                attributes.put("weight", faker.number().numberBetween(1, 100));
                attributes.put("width", faker.number().numberBetween(1, 100));

                // creating random amount of attributes
                if (random.nextBoolean()) {
                    attributes.put("height", faker.number().numberBetween(1, 100));
                }

                if (random.nextBoolean()) {
                    attributes.put("length", faker.number().numberBetween(1, 100));
                    attributes.put("price", faker.number().numberBetween(1, 100));
                }

                if (random.nextBoolean()) {
                    attributes.put("material", faker.commerce().material());
                    attributes.put("productionCountry", faker.address().country());
                }

                if (random.nextBoolean()) {
                    attributes.put("isSmartDevice", faker.bool().bool());
                    attributes.put("isElectronic", faker.bool().bool());
                }

                if (random.nextBoolean()) {
                    attributes.put("productionCity", faker.address().city());
                }

                productRepository.save(new Product(fakeProductName, fakeProducer, attributes));
            }
        }
    }
}
