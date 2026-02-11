package com.ananya.order_service.service;

import com.ananya.order_service.dto.OrderRequestDTO;
import com.ananya.order_service.dto.OrderResponseDTO;

public interface OrderService {
    OrderResponseDTO placeOrder(OrderRequestDTO request);
}
