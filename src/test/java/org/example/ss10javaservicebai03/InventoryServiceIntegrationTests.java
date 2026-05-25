package org.example.ss10javaservicebai03;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.example.ss10javaservicebai03.entity.Product;
import org.example.ss10javaservicebai03.entity.WarehouseKeeper;
import org.example.ss10javaservicebai03.repository.ProductRepository;
import org.example.ss10javaservicebai03.repository.WarehouseKeeperRepository;
import org.example.ss10javaservicebai03.service.InventoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class InventoryServiceIntegrationTests {

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private WarehouseKeeperRepository warehouseKeeperRepository;

    @BeforeEach
    void setup() {
        productRepository.deleteAll();
        warehouseKeeperRepository.deleteAll();
    }

    @Test
    void importExportAndLowStockWork() {
        WarehouseKeeper keeper = warehouseKeeperRepository.save(WarehouseKeeper.builder()
                .fullName("Nguyen Van A")
                .staffCode("K001")
                .build());
        productRepository.save(Product.builder()
                .name("Ban")
                .sku("SKU01")
                .quantity(2L)
                .build());

        Product imported = inventoryService.importStock("SKU01", 8L, keeper.getId());
        assertEquals(10L, imported.getQuantity());

        Product exported = inventoryService.exportStock("SKU01", 7L, keeper.getId());
        assertEquals(3L, exported.getQuantity());
        assertEquals(1, inventoryService.lowStock().size());
    }

    @Test
    void exportOverStockThrows() {
        WarehouseKeeper keeper = warehouseKeeperRepository.save(WarehouseKeeper.builder()
                .fullName("Nguyen Van B")
                .staffCode("K002")
                .build());
        productRepository.save(Product.builder()
                .name("Ghe")
                .sku("SKU02")
                .quantity(4L)
                .build());

        assertThrows(IllegalArgumentException.class, () -> inventoryService.exportStock("SKU02", 5L, keeper.getId()));
    }
}


