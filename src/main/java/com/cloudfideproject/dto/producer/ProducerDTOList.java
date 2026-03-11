package com.cloudfideproject.dto.producer;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class ProducerDTOList {
    private final List<ProducerDTO> producerList;

    public ProducerDTOList(List<ProducerDTO> producerDTOS) {
        this.producerList = producerDTOS;
    }
}
