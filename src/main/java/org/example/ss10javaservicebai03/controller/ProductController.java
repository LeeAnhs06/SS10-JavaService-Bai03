package org.example.ss10javaservicebai03.controller;

import org.example.ss10javaservicebai03.dto.ProductRequest;
import org.example.ss10javaservicebai03.entity.Product;
import org.example.ss10javaservicebai03.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody ProductRequest request) {
        if (request.getName() == null || request.getName().isBlank() || request.getSku() == null || request.getSku().isBlank()) {
            throw new IllegalArgumentException("Tên và SKU không được để trống!");
        }
        if (request.getQuantity() == null || request.getQuantity() < 0) {
            throw new IllegalArgumentException("Số lượng không hợp lệ!");
        }
        Product product = Product.builder()
                .name(request.getName())
                .sku(request.getSku())
                .quantity(request.getQuantity())
                .build();
        return ResponseEntity.ok(productRepository.save(product));
    }
}

