package com.cloudfideproject.service;

import com.cloudfideproject.dto.producer.ProducerDTO;
import com.cloudfideproject.dto.producer.ProducerDTOList;
import com.cloudfideproject.entity.Producer;
import com.cloudfideproject.repository.ProducerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProducerService {

    private final ProducerRepository producerRepository;

    public ProducerService(ProducerRepository producerRepository) {
        this.producerRepository = producerRepository;
    }

    public Producer saveProducer(Producer producer) {
        return producerRepository.save(producer);
    }

    public List<Producer> findAllProducers() {
        return producerRepository.findAll();
    }

    public ProducerDTOList getProducerDTOS() {
        List<Producer> producers = findAllProducers();

        List<ProducerDTO> producerDTOS = producers.stream()
                .map(producer -> new ProducerDTO(producer))
                .toList();

        return new ProducerDTOList(producerDTOS);
    }

    public List<Producer> findProducerByProducerName(String producerName) {
       try{
           return producerRepository.findByProducerName(producerName);
       } catch (Exception e) {
           System.out.println("Error while finding producer by producer name: " + producerName);
           throw new RuntimeException(e);
       }
    }
}
