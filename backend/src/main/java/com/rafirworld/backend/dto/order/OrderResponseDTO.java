package com.rafirworld.backend.dto.order;

import java.time.LocalDateTime;

public class OrderResponseDTO {

    private Long id;
    private Long productId;
    private int quantity;
    private double totalAmount;
    private double advanceAmount;
    private double remainingAmount;
    private String paymentType;
    private LocalDateTime orderDate;

    public OrderResponseDTO(
            Long id,
            Long productId,
            int quantity,
            double totalAmount,
            double advanceAmount,
            double remainingAmount,
            String paymentType,
            LocalDateTime orderDate
    ) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.advanceAmount = advanceAmount;
        this.remainingAmount = remainingAmount;
        this.paymentType = paymentType;
        this.orderDate = orderDate;
    }

    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getAdvanceAmount() {
        return advanceAmount;
    }

    public double getRemainingAmount() {
        return remainingAmount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }
}