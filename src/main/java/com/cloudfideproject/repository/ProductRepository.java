package com.cloudfideproject.repository;

import com.cloudfideproject.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    @Query(value = """
            SELECT * FROM product\s
                        WHERE attributes LIKE CONCAT('%"color":"', :color, '"%')
            """,
            nativeQuery = true)
    List<Product> findByColorInJson(
            @Param("color") String color
    );
}
