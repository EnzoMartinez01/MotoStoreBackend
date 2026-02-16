package com.store.motostore.service.impl;

import com.store.motostore.entity.order.Order;
import com.store.motostore.exception.OrderStatus;
import com.store.motostore.repository.OrderRepository;
import com.store.motostore.service.IInventoryService;
import com.store.motostore.service.IOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements IOrderService {
    
    private final OrderRepository orderRepository;
    private final IInventoryService inventoryService;

    @Override
    @Transactional
    public void cancelOrder(Integer orderId) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        if (order.getStatus().equals(OrderStatus.DELIVERED.name())) {
            throw new RuntimeException("Cannot cancel delivered order");
        }
        
        order.setStatus(OrderStatus.CANCELLED.name());
        orderRepository.save(order);
    }

    @Override
    @Transactional
    public void confirmOrder(Integer orderId) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        order.setStatus(OrderStatus.PROCESSING.name());
        orderRepository.save(order);
    }

    @Override
    public Order getOrder(Integer orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
