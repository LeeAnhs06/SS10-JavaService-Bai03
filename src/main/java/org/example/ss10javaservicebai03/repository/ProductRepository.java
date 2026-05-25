package org.example.ss10javaservicebai03.repository;

import java.util.List;
import java.util.Optional;
import org.example.ss10javaservicebai03.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    List<Product> findByQuantityLessThan(Long quantity);

    @Query("select p.quantity from Product p where p.sku = :sku")
    Optional<Long> findQuantityBySku(@Param("sku") String sku);

    @Modifying
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.sku = :sku")
    int increaseQuantityBySku(@Param("sku") String sku, @Param("quantity") Long quantity);

    @Modifying
    @Query("update Product p set p.quantity = p.quantity - :quantity where p.sku = :sku")
    int decreaseQuantityBySku(@Param("sku") String sku, @Param("quantity") Long quantity);
}

