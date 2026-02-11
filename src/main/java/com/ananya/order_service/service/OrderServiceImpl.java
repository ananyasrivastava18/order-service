package com.ananya.order_service.service;

import com.ananya.order_service.client.InventoryClient;
import com.ananya.order_service.client.UserClient;
import com.ananya.order_service.dto.OrderRequestDTO;
import com.ananya.order_service.dto.OrderResponseDTO;
import com.ananya.order_service.exception.OrderException;
import com.ananya.order_service.model.Order;
import com.ananya.order_service.model.OrderStatus;
import com.ananya.order_service.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final UserClient userClient;
    private final InventoryClient inventoryClient;
    private final OrderRepository orderRepository;

    public OrderServiceImpl(
            UserClient userClient,
            InventoryClient inventoryClient,
            OrderRepository orderRepository
    ) {
        this.userClient = userClient;
        this.inventoryClient = inventoryClient;
        this.orderRepository = orderRepository;
    }

    @Override
    public OrderResponseDTO placeOrder(OrderRequestDTO request) {

        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setProductCode(request.getProductCode());
        order.setQuantity(request.getQuantity());
        order.setStatus(OrderStatus.INITIATED);
        orderRepository.save(order);

        try {
            // 1️⃣ Validate user
            if (!userClient.isUserValid(request.getUserId())) {
                throw new OrderException("Invalid user");
            }
            order.setStatus(OrderStatus.USER_VALIDATED);

            // 2️⃣ Check inventory
            if (!inventoryClient.isStockAvailable(
                    request.getProductCode(),
                    request.getQuantity())) {
                throw new OrderException("Insufficient stock");
            }
            order.setStatus(OrderStatus.STOCK_CONFIRMED);

            // 3️⃣ Deduct stock
            inventoryClient.deductStock(
                    request.getProductCode(),
                    request.getQuantity()
            );

            // 4️⃣ Complete order
            order.setStatus(OrderStatus.COMPLETED);

        } catch (Exception ex) {
            order.setStatus(OrderStatus.FAILED);
            throw ex;
        }

        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(order.getId());
        response.setStatus(order.getStatus().name());
        return response;
    }
}
