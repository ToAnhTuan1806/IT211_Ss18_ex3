package com.example.ex3.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Người đặt hàng
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Ngày tạo đơn
    private LocalDateTime createdDate;

    // Trạng thái đơn hàng
    private String status;

    // Tổng tiền
    private BigDecimal totalMoney;
}