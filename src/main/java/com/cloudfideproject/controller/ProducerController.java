package com.cloudfideproject.controller;

import com.cloudfideproject.dto.ProducerDTO;
import com.cloudfideproject.dto.ProducerDTOS;
import com.cloudfideproject.entity.Producer;
import com.cloudfideproject.service.ProducerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProducerController {
    private final ProducerService producerService;

    public ProducerController(ProducerService producerService) {
        this.producerService = producerService;
    }


    @GetMapping("/producers")
    public ProducerDTOS producers() {
        return producerService.getProducerDTOS();
    }

}
