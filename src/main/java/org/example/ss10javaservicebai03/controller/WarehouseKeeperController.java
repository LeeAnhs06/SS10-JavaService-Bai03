package org.example.ss10javaservicebai03.controller;

import org.example.ss10javaservicebai03.dto.KeeperRequest;
import org.example.ss10javaservicebai03.entity.WarehouseKeeper;
import org.example.ss10javaservicebai03.repository.WarehouseKeeperRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/keepers")
public class WarehouseKeeperController {

    private final WarehouseKeeperRepository warehouseKeeperRepository;

    public WarehouseKeeperController(WarehouseKeeperRepository warehouseKeeperRepository) {
        this.warehouseKeeperRepository = warehouseKeeperRepository;
    }

    @PostMapping
    public ResponseEntity<WarehouseKeeper> create(@RequestBody KeeperRequest request) {
        if (request.getFullName() == null || request.getFullName().isBlank() || request.getStaffCode() == null || request.getStaffCode().isBlank()) {
            throw new IllegalArgumentException("Tên và mã nhân viên kho không được để trống!");
        }
        WarehouseKeeper keeper = WarehouseKeeper.builder()
                .fullName(request.getFullName())
                .staffCode(request.getStaffCode())
                .build();
        return ResponseEntity.ok(warehouseKeeperRepository.save(keeper));
    }
}

