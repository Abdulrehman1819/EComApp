package com.example.SpringEcom.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
public class OrderItem {
@Id
    private int id;
@ManyToOne
private Product product;
private int quantity;
private int totalPrice;
@ManyToOne  (fetch = FetchType.LAZY)
private Order order;
}
