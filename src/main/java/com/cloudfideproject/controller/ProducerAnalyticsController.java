package com.cloudfideproject.controller;

import com.cloudfideproject.dto.ProducerAnalyticsDTO;
import com.cloudfideproject.service.ProducerAnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerAnalyticsController {

    private final ProducerAnalyticsService producerAnalyticsService;

    public ProducerAnalyticsController(ProducerAnalyticsService producerAnalyticsService) {
        this.producerAnalyticsService = producerAnalyticsService;
    }

    @GetMapping("/analytics/producers")
    public ResponseEntity<ProducerAnalyticsDTO> getProducerAnalytics() {
        return ResponseEntity.ok(producerAnalyticsService.generateProducerAnalytics());
    }
}
