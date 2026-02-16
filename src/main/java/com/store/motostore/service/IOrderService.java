package com.store.motostore.service;

import com.store.motostore.entity.order.Order;

public interface IOrderService {
    void cancelOrder(Integer orderId);
    void confirmOrder(Integer orderId);
    Order getOrder(Integer orderId);
}
