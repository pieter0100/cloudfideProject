package com.cloudfideproject.controller;

import com.cloudfideproject.dto.producer.ProducerDTOList;
import com.cloudfideproject.service.ProducerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerController {
    private final ProducerService producerService;

    public ProducerController(ProducerService producerService) {
        this.producerService = producerService;
    }


    @GetMapping("/producers")
    public ProducerDTOList producers() {
        return producerService.getProducerDTOS();
    }

}
