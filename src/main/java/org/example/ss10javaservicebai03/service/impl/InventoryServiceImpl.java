package org.example.ss10javaservicebai03.service.impl;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.ss10javaservicebai03.entity.Product;
import org.example.ss10javaservicebai03.entity.WarehouseKeeper;
import org.example.ss10javaservicebai03.exception.ResourceNotFoundException;
import org.example.ss10javaservicebai03.repository.ProductRepository;
import org.example.ss10javaservicebai03.repository.WarehouseKeeperRepository;
import org.example.ss10javaservicebai03.service.InventoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public InventoryServiceImpl(ProductRepository productRepository, WarehouseKeeperRepository warehouseKeeperRepository) {
        this.productRepository = productRepository;
        this.warehouseKeeperRepository = warehouseKeeperRepository;
    }

    @Override
    @Transactional
    public Product importStock(String sku, Long quantity, Long keeperId) {
        validateQuantity(quantity);
        warehouseKeeperRepository.findById(keeperId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy mã nhân viên kho!"));
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy mã SKU!"));
        product.setQuantity(product.getQuantity() + quantity);
        return productRepository.save(product);
    }

    @Override
    @Transactional
    public Product exportStock(String sku, Long quantity, Long keeperId) {
        validateQuantity(quantity);
        warehouseKeeperRepository.findById(keeperId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy mã nhân viên kho!"));
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy mã SKU!"));
        Long currentQuantity = productRepository.findQuantityBySku(product.getSku())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy mã SKU!"));
        if (quantity > currentQuantity) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }
        productRepository.decreaseQuantityBySku(product.getSku(), quantity);
        entityManager.clear();
        return productRepository.findBySku(product.getSku()).orElse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> lowStock() {
        return productRepository.findByQuantityLessThan(5L);
    }

    private void validateQuantity(Long quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0!");
        }
    }
}

