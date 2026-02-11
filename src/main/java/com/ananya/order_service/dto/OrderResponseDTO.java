package com.ananya.order_service.dto;

public class OrderResponseDTO {

    private Long orderId;
    private String status;

    public Long getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
