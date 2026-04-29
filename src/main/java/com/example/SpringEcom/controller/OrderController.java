package com.example.SpringEcom.controller;

import com.example.SpringEcom.model.DTO.OrderRequest;
import com.example.SpringEcom.model.DTO.OrderResponse;
import com.example.SpringEcom.model.Order;
import com.example.SpringEcom.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class OrderController {
    @Autowired
    private OrderService service;
    @PostMapping("orders/place")
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody OrderRequest request){
         OrderResponse response=service.placeOrder(request);
         return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @GetMapping("/orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders(){
        System.out.println("Getting Orders");
        List<OrderResponse> response=service.getAllOrders();
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
}
