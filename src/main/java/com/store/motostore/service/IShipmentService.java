package com.store.motostore.service;

import com.store.motostore.entity.order.Shipment;

public interface IShipmentService {
    Shipment createShipment(Integer orderId, String carrier, String serviceLevel);
    void updateTracking(Integer shipmentId, String trackingNumber);
    void markDelivered(Integer shipmentId);
}
