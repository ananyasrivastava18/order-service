package com.ananya.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "user-service",
        url = "http://localhost:8081",
        configuration = com.ananya.order_service.config.FeignConfig.class
)
public interface UserClient {

    @GetMapping("/api/users/{userId}/exists")
    Boolean isUserValid(@PathVariable Long userId);
}
