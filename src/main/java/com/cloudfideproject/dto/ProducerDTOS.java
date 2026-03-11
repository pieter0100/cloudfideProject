package com.cloudfideproject.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class ProducerDTOS {
    private List<ProducerDTO> producerList;

    public ProducerDTOS(List<ProducerDTO> producerDTOS) {
        this.producerList = producerDTOS;
    }
}
