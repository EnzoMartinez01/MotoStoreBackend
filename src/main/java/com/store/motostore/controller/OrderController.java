package com.store.motostore.controller;

import com.store.motostore.service.ICheckoutService;
import com.store.motostore.service.IOrderService;
import com.store.motostore.entity.order.Order;
import com.store.motostore.repository.OrderRepository;
import com.store.motostore.dto.CheckoutRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    
    private final ICheckoutService checkoutService;
    private final IOrderService orderService;
    private final OrderRepository orderRepository;

    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(@RequestBody CheckoutRequest request) {
        Integer userId = 1; // TODO: Get from SecurityContext
        Order order = checkoutService.checkout(userId, request.getShippingAddressId(), request.getCouponCode());
        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<List<Order>> getOrders() {
        Integer userId = 1;
        return ResponseEntity.ok(orderRepository.findByUserIdOrderByCreatedAtDesc(userId));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrder(@PathVariable Integer orderId) {
        return orderRepository.findById(orderId)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<Void> cancelOrder(@PathVariable Integer orderId) {
        orderService.cancelOrder(orderId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{orderId}/confirm")
    public ResponseEntity<Void> confirmOrder(@PathVariable Integer orderId) {
        orderService.confirmOrder(orderId);
        return ResponseEntity.ok().build();
    }
}
