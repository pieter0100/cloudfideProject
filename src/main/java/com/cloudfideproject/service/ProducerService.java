package com.cloudfideproject.service;

import com.cloudfideproject.dto.ProducerDTO;
import com.cloudfideproject.dto.ProducerDTOS;
import com.cloudfideproject.entity.Producer;
import com.cloudfideproject.repository.ProducerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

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

    public ProducerDTOS getProducerDTOS() {
        List<Producer> producers = findAllProducers();

        Stream<Producer> producerStream = producers.stream();

        List<ProducerDTO> producerDTOS = producerStream
                .map(producer -> new ProducerDTO(producer))
                .toList();

        return new ProducerDTOS(producerDTOS);
    }



}
