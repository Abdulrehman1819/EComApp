package com.example.SpringEcom.model.DTO;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
