package com.store.motostore.service.impl;

import com.store.motostore.exception.OrderStatus;
import com.store.motostore.service.IInventoryService;
import com.store.motostore.service.ICheckoutService;
import com.store.motostore.entity.order.*;
import com.store.motostore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CheckoutServiceImpl implements ICheckoutService {
    
    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final IInventoryService inventoryService;

    @Override
    @Transactional
    public Order checkout(Integer userId, Integer shippingAddressId, String couponCode) {
        Cart cart = cartRepository.findByUserIdAndStatus(userId, "ACTIVE")
            .orElseThrow(() -> new RuntimeException("Cart not found"));

        Order order = new Order();
        order.setStatus(OrderStatus.PENDING_PAYMENT.name());
        order.setCreatedAt(LocalDateTime.now());
        order.setCouponCode(couponCode);
        order.setCurrency("PEN");
        
        BigDecimal subtotal = BigDecimal.ZERO;
        
        order.setSubtotal(subtotal);
        order.setShippingCost(BigDecimal.ZERO);
        order.setDiscountTotal(BigDecimal.ZERO);
        order.setTotal(subtotal);

        return orderRepository.save(order);
    }
}
