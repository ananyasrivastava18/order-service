package com.ananya.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "inventory-service",
        url = "http://localhost:8080",
        configuration = com.ananya.order_service.config.FeignConfig.class
)
public interface InventoryClient {

    @GetMapping("/api/inventory/{productCode}/available")
    Boolean isStockAvailable(
            @PathVariable String productCode,
            @RequestParam Integer quantity
    );

    @PutMapping("/api/inventory/{productCode}/deduct")
    void deductStock(
            @PathVariable String productCode,
            @RequestParam Integer quantity
    );
}
