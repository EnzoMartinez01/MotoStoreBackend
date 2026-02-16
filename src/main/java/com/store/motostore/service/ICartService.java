package com.store.motostore.service;

import com.store.motostore.entity.order.Cart;

public interface ICartService {
    Cart addItem(Integer userId, Integer skuId, Integer quantity);
    Cart updateItem(Integer userId, Integer cartItemId, Integer quantity);
    void removeItem(Integer userId, Integer cartItemId);
    Cart getActiveCart(Integer userId);
    void applyCoupon(Integer userId, String couponCode);
}
