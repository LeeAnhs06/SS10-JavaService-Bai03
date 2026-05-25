package org.example.ss10javaservicebai03.controller;

import java.util.List;
import org.example.ss10javaservicebai03.dto.InventoryRequest;
import org.example.ss10javaservicebai03.entity.Product;
import org.example.ss10javaservicebai03.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/import")
    public ResponseEntity<Product> importStock(@RequestBody InventoryRequest request) {
        return ResponseEntity.ok(inventoryService.importStock(request.getSku(), request.getQuantity(), request.getKeeperId()));
    }

    @PostMapping("/export")
    public ResponseEntity<Product> exportStock(@RequestBody InventoryRequest request) {
        return ResponseEntity.ok(inventoryService.exportStock(request.getSku(), request.getQuantity(), request.getKeeperId()));
    }

    @GetMapping("/low-stock")
    public ResponseEntity<List<Product>> lowStock() {
        return ResponseEntity.ok(inventoryService.lowStock());
    }
}

