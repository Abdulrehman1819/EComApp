package com.example.SpringEcom.model.DTO;

import org.hibernate.query.Order;

import java.util.List;

public record OrderRequest (
        String CustomerName,
        String email,
        List<OrderItemRequest>items
){

}
