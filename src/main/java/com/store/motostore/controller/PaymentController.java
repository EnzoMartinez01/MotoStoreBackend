package com.store.motostore.controller;

import com.store.motostore.entity.order.Payment;
import com.store.motostore.service.IPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
    
    private final IPaymentService paymentService;

    @PostMapping("/intent")
    public ResponseEntity<Payment> createIntent(@RequestParam Integer orderId, @RequestParam String idempotencyKey) {
        return ResponseEntity.ok(paymentService.createPaymentIntent(orderId, idempotencyKey));
    }

    @PostMapping("/webhook/{provider}")
    public ResponseEntity<Void> webhook(@PathVariable String provider, @RequestBody String payload) {
        paymentService.processWebhook(provider, payload);
        return ResponseEntity.ok().build();
    }
}
