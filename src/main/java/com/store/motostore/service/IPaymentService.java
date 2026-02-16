package com.store.motostore.service;

import com.store.motostore.entity.order.Payment;

public interface IPaymentService {
    Payment createPaymentIntent(Integer orderId, String idempotencyKey);
    void processWebhook(String provider, String payload);
    void approvePayment(Integer paymentId);
    void failPayment(Integer paymentId);
}
