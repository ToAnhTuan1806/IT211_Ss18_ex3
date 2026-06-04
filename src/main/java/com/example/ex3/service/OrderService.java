package com.example.ex3.service;

import com.example.ex3.dto.CreateOrderRequest;
import com.example.ex3.dto.OrderItemRequest;
import com.example.ex3.dto.UpdateOrderStatusRequest;
import com.example.ex3.entity.Order;
import com.example.ex3.entity.OrderItem;
import com.example.ex3.entity.Product;
import com.example.ex3.entity.User;
import com.example.ex3.repository.OrderItemRepository;
import com.example.ex3.repository.OrderRepository;
import com.example.ex3.repository.ProductRepository;
import com.example.ex3.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    // Tạo đơn hàng cho user đang đăng nhập
    public Order createOrder(CreateOrderRequest request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        Order order = Order.builder()
                .user(user)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .totalMoney(BigDecimal.ZERO)
                .build();

        orderRepository.save(order);

        BigDecimal totalMoney = BigDecimal.ZERO;

        for (OrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

            BigDecimal itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceBuy(product.getPrice())
                    .build();

            orderItemRepository.save(orderItem);

            totalMoney = totalMoney.add(itemTotal);
        }

        order.setTotalMoney(totalMoney);
        return orderRepository.save(order);
    }

    // Xem đơn của bản thân
    public List<Order> getMyOrders() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return orderRepository.findByUserEmail(email);
    }

    // STAFF hoặc ADMIN xem tất cả đơn
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // STAFF cập nhật trạng thái đơn
    public Order updateStatus(Long id, UpdateOrderStatusRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng"));

        order.setStatus(request.getStatus());
        return orderRepository.save(order);
    }
}