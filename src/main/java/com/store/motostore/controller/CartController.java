package com.store.motostore.controller;

import com.store.motostore.entity.order.Cart;
import com.store.motostore.service.ICartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    
    private final ICartService cartService;

    @PostMapping("/items")
    public ResponseEntity<Cart> addItem(@RequestParam Integer skuId, @RequestParam Integer quantity) {
        Integer userId = 1; // TODO: Get from SecurityContext
        return ResponseEntity.ok(cartService.addItem(userId, skuId, quantity));
    }

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<Cart> updateItem(@PathVariable Integer cartItemId, @RequestParam Integer quantity) {
        Integer userId = 1;
        return ResponseEntity.ok(cartService.updateItem(userId, cartItemId, quantity));
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<Void> removeItem(@PathVariable Integer cartItemId) {
        Integer userId = 1;
        cartService.removeItem(userId, cartItemId);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Cart> getCart() {
        Integer userId = 1;
        return ResponseEntity.ok(cartService.getActiveCart(userId));
    }

    @PostMapping("/coupon")
    public ResponseEntity<Void> applyCoupon(@RequestParam String couponCode) {
        Integer userId = 1;
        cartService.applyCoupon(userId, couponCode);
        return ResponseEntity.ok().build();
    }
}
