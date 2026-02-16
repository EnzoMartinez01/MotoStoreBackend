package com.store.motostore.service;

import com.store.motostore.entity.order.Order;

public interface ICheckoutService {
    Order checkout(Integer userId, Integer shippingAddressId, String couponCode);
}
