    package com.example.SpringEcom.model.DTO;

    public record OrderItemResponse (
            String productName,
            int quantity,
            int totalPrice
    )
    {
    }
