package com.example.ex3.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Đơn hàng
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    // Sản phẩm
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    // Số lượng mua
    private Integer quantity;

    // Giá tại thời điểm mua
    private BigDecimal priceBuy;
}