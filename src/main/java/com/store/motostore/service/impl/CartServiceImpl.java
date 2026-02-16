package com.store.motostore.service.impl;

import com.store.motostore.entity.order.Cart;
import com.store.motostore.repository.CartRepository;
import com.store.motostore.service.ICartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements ICartService {
    
    private final CartRepository cartRepository;

    @Override
    @Transactional
    public Cart addItem(Integer userId, Integer skuId, Integer quantity) {
        Cart cart = cartRepository.findByUserIdAndStatus(userId, "ACTIVE")
            .orElseGet(() -> createNewCart(userId));
        
        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    @Override
    @Transactional
    public Cart updateItem(Integer userId, Integer cartItemId, Integer quantity) {
        Cart cart = getActiveCart(userId);
        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    @Override
    @Transactional
    public void removeItem(Integer userId, Integer cartItemId) {
        Cart cart = getActiveCart(userId);
        cart.setUpdatedAt(LocalDateTime.now());
        cartRepository.save(cart);
    }

    @Override
    public Cart getActiveCart(Integer userId) {
        return cartRepository.findByUserIdAndStatus(userId, "ACTIVE")
            .orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    @Override
    @Transactional
    public void applyCoupon(Integer userId, String couponCode) {
        Cart cart = getActiveCart(userId);
        cart.setUpdatedAt(LocalDateTime.now());
        cartRepository.save(cart);
    }

    private Cart createNewCart(Integer userId) {
        Cart cart = new Cart();
        cart.setStatus("ACTIVE");
        cart.setUpdatedAt(LocalDateTime.now());
        return cart;
    }
}
