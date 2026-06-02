package com.example.inventory.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceTrackingAspect {

    @Around(
            value = "execution(* com.example.inventory.service.InventoryService.inspectInventory(..)) " +
                    "&& args(username, role)",
            argNames = "joinPoint,username,role"
    )
    public Object trackInspectInventoryTime(
            ProceedingJoinPoint joinPoint,
            String username,
            String role
    ) throws Throwable {
        long start = System.currentTimeMillis();

        try {
            return joinPoint.proceed();
        } finally {
            long end = System.currentTimeMillis();
            long duration = end - start;

            System.out.println(
                    "PERFORMANCE LOG: inspectInventory được gọi bởi user "
                            + username + " chạy trong " + duration + "ms"
            );
        }
    }
}