package com.example.it210_session15_bai4.repository;

import com.example.it210_session15_bai4.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    @Modifying(clearAutomatically = true)
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.price = p.price * (1 - :discount / 100)
        WHERE p.category = :category
          AND p.status = 'ACTIVE'
    """)
    int bulkUpdatePrice(
            @Param("category") String category,
            @Param("discount") double discount
    );
}