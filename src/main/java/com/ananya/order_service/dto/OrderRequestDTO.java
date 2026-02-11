package com.ananya.order_service.dto;

public class OrderRequestDTO {

    private Long userId;
    private String productCode;
    private Integer quantity;

    public Long getUserId() {
        return userId;
    }

    public String getProductCode() {
        return productCode;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
