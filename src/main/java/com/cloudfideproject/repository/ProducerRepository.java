package com.cloudfideproject.repository;

import com.cloudfideproject.entity.Producer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProducerRepository extends JpaRepository<Producer, UUID> {
    List<Producer> findByProducerName(String producerName);
}
