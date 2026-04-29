package com.example.SpringEcom.service;

import com.example.SpringEcom.OrderMapper;
import com.example.SpringEcom.model.DTO.OrderItemRequest;
import com.example.SpringEcom.model.DTO.OrderItemResponse;
import com.example.SpringEcom.model.DTO.OrderRequest;
import com.example.SpringEcom.model.DTO.OrderResponse;
import com.example.SpringEcom.model.Order;
import com.example.SpringEcom.model.OrderItem;
import com.example.SpringEcom.model.Product;
import com.example.SpringEcom.repo.OrderRepo;
import com.example.SpringEcom.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class OrderService {
    @Autowired
    ProductRepo productRepo;
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    OrderRepo orderRepo;
    public OrderResponse placeOrder(OrderRequest request) {
    Order order=new Order();
    String orderId="ORD"+ UUID.randomUUID().toString().substring(0,8).toUpperCase();
    order.setOrderId(orderId);
    order.setCustomerName(request.CustomerName());
    order.setStatus("PLACED");
    order.setEmail(request.email());
    order.setOrderDate(LocalDate.now());
    List<OrderItem> orderItems=new ArrayList<>();
    for(OrderItemRequest itemReq:request.items()){
        Product product=new Product();
        productRepo.findById(itemReq.productId()).orElseThrow(()->new RuntimeException("Product Not Found"));
        product.setStockQuantity(product.getStockQuantity()-itemReq.quantity());
        productRepo.save(product);
        OrderItem orderItem= OrderItem.builder().product(product).quantity(itemReq.quantity()).totalPrice(product.getPrice()*itemReq.quantity()).order(order).build();
        orderItems.add(orderItem);
    }
    order.setOrderItems(orderItems);
    List<OrderItemResponse> orderItemResponses=new ArrayList<>();
    for(OrderItem orderItem:order.getOrderItems()){
        OrderItemResponse response=new OrderItemResponse(
        orderItem.getProduct().getName(),
        orderItem.getQuantity(),
        orderItem.getTotalPrice()
);
    orderItemResponses.add(response);
    }
    Order savedOrder=  orderRepo.save(order);
    OrderResponse response=new OrderResponse(
            savedOrder.getOrderId(),
            savedOrder.getCustomerName(),
            savedOrder.getEmail(),
            savedOrder.getStatus(),
            savedOrder.getOrderDate(),
            orderItemResponses
    );
    return response;
    }
    public List<OrderResponse> getAllOrders() {
        return orderRepo.findAll()
                .stream()
                .map(orderMapper::toDto)
                .toList();
    }
//    public List<OrderResponse> getAllOrders()
//    {
//    List<Order>orders=orderRepo.findAll();
//    List<OrderResponse> orderResponse=new ArrayList<>();
//    for(Order order:orders){
//       List<OrderItemResponse>  item=new ArrayList<>();
//        for(OrderItem items:order.getOrderItems()){
//            OrderItemResponse oneItem=new OrderItemResponse(
//                    items.getProduct().getName(),
//                    items.getQuantity(),
//                    items.getTotalPrice()
//            );
//            item.add(oneItem);
//        }
//        OrderResponse oneOrder=new OrderResponse(
//                order.getOrderId(),
//                order.getCustomerName(),
//                order.getEmail(),
//                order.getStatus(),
//                order.getOrderDate(),
//                item
//        );
//        orderResponse.add(oneOrder);
//    }
//    return orderResponse;
//    }
}
