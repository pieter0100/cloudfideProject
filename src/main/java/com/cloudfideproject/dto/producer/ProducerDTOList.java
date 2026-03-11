package com.cloudfideproject.dto.producer;

import lombok.Getter;

import java.util.List;

@Getter
public class ProducerDTOList {
    private final List<ProducerDTO> producerList;

    public ProducerDTOList(List<ProducerDTO> producerDTOS) {
        this.producerList = producerDTOS;
    }
}
