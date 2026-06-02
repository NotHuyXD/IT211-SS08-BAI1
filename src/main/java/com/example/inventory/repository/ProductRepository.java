package com.example.inventory.repository;

import com.example.inventory.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySku(String sku);

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity + :quantity WHERE p.sku = :sku")
    int increaseQuantity(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );

    @Modifying
    @Transactional
    @Query("""
           UPDATE Product p 
           SET p.quantity = p.quantity - :quantity 
           WHERE p.sku = :sku AND p.quantity >= :quantity
           """)
    int decreaseQuantity(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );

    @Query("SELECT COALESCE(SUM(p.quantity), 0) FROM Product p")
    Long getTotalQuantity();

    @Query("SELECT COALESCE(SUM(p.quantity * p.price), 0) FROM Product p")
    Double getTotalValue();
}