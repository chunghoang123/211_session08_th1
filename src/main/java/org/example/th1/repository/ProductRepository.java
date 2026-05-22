package org.example.th1.repository;

import org.example.th1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    // JPQL Update trực tiếp — không load entity lên bộ nhớ
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity + :qty WHERE p.sku = :sku")
    int increaseQuantity(@Param("sku") String sku, @Param("qty") int qty);

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity - :qty WHERE p.sku = :sku AND p.quantity >= :qty")
    int decreaseQuantity(@Param("sku") String sku, @Param("qty") int qty);

    @Query("SELECT COALESCE(SUM(p.quantity), 0) FROM Product p")
    Integer sumAllQuantities();

    @Query("SELECT COALESCE(SUM(p.quantity * p.price), 0.0) FROM Product p")
    Double sumAllValues();
}
