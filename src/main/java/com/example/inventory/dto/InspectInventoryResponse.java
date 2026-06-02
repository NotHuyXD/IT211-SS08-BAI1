package com.example.inventory.dto;

public class InspectInventoryResponse {

    private Long totalQuantity;
    private Double totalValue;

    public InspectInventoryResponse() {
    }

    public InspectInventoryResponse(Long totalQuantity, Double totalValue) {
        this.totalQuantity = totalQuantity;
        this.totalValue = totalValue;
    }

    public Long getTotalQuantity() {
        return totalQuantity;
    }

    public Double getTotalValue() {
        return totalValue;
    }
}