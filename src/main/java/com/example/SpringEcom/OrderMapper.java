package com.example.SpringEcom;

import com.example.SpringEcom.model.DTO.OrderItemResponse;
import com.example.SpringEcom.model.DTO.OrderResponse;
import com.example.SpringEcom.model.Order;
import com.example.SpringEcom.model.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(source = "orderItems", target = "items")
    @Mapping(source = "orderDate", target = "orderDate")
    OrderResponse toDto(Order order);

    @Mapping(source = "product.name", target = "productName")
    OrderItemResponse toItemDto(OrderItem item);
}
