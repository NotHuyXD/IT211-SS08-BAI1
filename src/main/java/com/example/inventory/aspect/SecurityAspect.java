package com.example.inventory.aspect;

import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before(
            value = "execution(* com.example.inventory.service.InventoryService.deleteProduct(..)) " +
                    "&& args(id, username, role)",
            argNames = "id,username,role"
    )
    public void checkAdminPermission(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException(
                    "User " + username + " không có quyền xóa sản phẩm. Chỉ ADMIN được phép thực hiện."
            );
        }
    }
}