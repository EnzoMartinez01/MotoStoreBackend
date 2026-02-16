package com.store.motostore.service.impl;

import com.store.motostore.entity.order.Order;
import com.store.motostore.entity.order.Payment;
import com.store.motostore.exception.OrderStatus;
import com.store.motostore.repository.OrderRepository;
import com.store.motostore.service.IPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements IPaymentService {
    
    private final OrderRepository orderRepository;

    @Override
    @Transactional
    public Payment createPaymentIntent(Integer orderId, String idempotencyKey) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setIdempotencyKey(idempotencyKey);
        payment.setAmount(order.getTotal());
        payment.setStatus("PENDING");
        payment.setCreatedAt(LocalDateTime.now());
        return payment;
    }

    @Override
    @Transactional
    public void processWebhook(String provider, String payload) {
        // Implementar lógica de webhook según proveedor
    }

    @Override
    @Transactional
    public void approvePayment(Integer paymentId) {
        // Actualizar estado de pago y orden
    }

    @Override
    @Transactional
    public void failPayment(Integer paymentId) {
        // Marcar pago como fallido y liberar stock
    }
}
