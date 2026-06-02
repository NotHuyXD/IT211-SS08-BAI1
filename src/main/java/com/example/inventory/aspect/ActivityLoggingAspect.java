package com.example.inventory.aspect;

import com.example.inventory.entity.InventoryLog;
import com.example.inventory.repository.InventoryLogRepository;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class ActivityLoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    public ActivityLoggingAspect(InventoryLogRepository inventoryLogRepository) {
        this.inventoryLogRepository = inventoryLogRepository;
    }

    @AfterReturning(
            value = "execution(* com.example.inventory.service.InventoryService.stockIn(..)) " +
                    "&& args(sku, quantity, username, role)",
            argNames = "sku,quantity,username,role"
    )
    public void logStockIn(String sku, Integer quantity, String username, String role) {
        saveLog(username, "STOCK_IN", sku, quantity);
    }

    @AfterReturning(
            value = "execution(* com.example.inventory.service.InventoryService.stockOut(..)) " +
                    "&& args(sku, quantity, username, role)",
            argNames = "sku,quantity,username,role"
    )
    public void logStockOut(String sku, Integer quantity, String username, String role) {
        saveLog(username, "STOCK_OUT", sku, quantity);
    }

    private void saveLog(String username, String action, String sku, Integer quantity) {
        LocalDateTime now = LocalDateTime.now();

        String detail = "[" + now + "] - User: " + username
                + " performed " + action
                + " successfully. SKU: " + sku
                + ". Quantity changed: " + quantity;

        InventoryLog log = new InventoryLog();
        log.setTimestamp(now);
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(detail);

        inventoryLogRepository.save(log);
    }
}