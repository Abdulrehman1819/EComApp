package com.example.SpringEcom.model.DTO;

import jakarta.persistence.Column;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        String orderId,
        String customerName,
        String email,
        String status,
        @Column(name = "order_date")
        LocalDate orderDate,
        List<OrderItemResponse> items
) {
}
