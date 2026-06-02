package com.example.inventory.controller;

import com.example.inventory.dto.InspectInventoryResponse;
import com.example.inventory.dto.MessageResponse;
import com.example.inventory.dto.StockRequest;
import com.example.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final InventoryService inventoryService;

    public ProductController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/stock-in")
    public ResponseEntity<MessageResponse> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        MessageResponse response = inventoryService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/stock-out")
    public ResponseEntity<MessageResponse> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        MessageResponse response = inventoryService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/inspect")
    public ResponseEntity<InspectInventoryResponse> inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        InspectInventoryResponse response = inventoryService.inspectInventory(username, role);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable Long id
    ) {
        inventoryService.deleteProduct(id, username, role);
        return ResponseEntity.noContent().build();
    }
}