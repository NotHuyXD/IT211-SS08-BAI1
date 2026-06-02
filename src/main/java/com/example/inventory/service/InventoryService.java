package com.example.inventory.service;

import com.example.inventory.dto.InspectInventoryResponse;
import com.example.inventory.dto.MessageResponse;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public MessageResponse stockIn(String sku, Integer quantity, String username, String role) {
        if (!productRepository.existsBySku(sku)) {
            throw new RuntimeException("Không tìm thấy sản phẩm có SKU = " + sku);
        }

        productRepository.increaseQuantity(sku, quantity);

        return new MessageResponse("Nhập kho thành công cho SKU = " + sku);
    }

    public MessageResponse stockOut(String sku, Integer quantity, String username, String role) {
        int updatedRows = productRepository.decreaseQuantity(sku, quantity);

        if (updatedRows == 0) {
            throw new RuntimeException("Không tìm thấy SKU hoặc số lượng tồn kho không đủ");
        }

        return new MessageResponse("Xuất kho thành công cho SKU = " + sku);
    }

    public InspectInventoryResponse inspectInventory(String username, String role) {
        Long totalQuantity = productRepository.getTotalQuantity();
        Double totalValue = productRepository.getTotalValue();

        return new InspectInventoryResponse(totalQuantity, totalValue);
    }

    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sản phẩm có id = " + id);
        }

        productRepository.deleteById(id);
    }
}