package com.store.motostore.service.impl;

import com.store.motostore.entity.order.Order;
import com.store.motostore.entity.order.Shipment;
import com.store.motostore.exception.OrderStatus;
import com.store.motostore.exception.ShipmentStatus;
import com.store.motostore.repository.OrderRepository;
import com.store.motostore.service.IShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ShipmentServiceImpl implements IShipmentService {
    
    private final OrderRepository orderRepository;

    @Override
    @Transactional
    public Shipment createShipment(Integer orderId, String carrier, String serviceLevel) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        Shipment shipment = new Shipment();
        shipment.setOrder(order);
        shipment.setCarrier(carrier);
        shipment.setServiceLevel(serviceLevel);
        shipment.setStatus(ShipmentStatus.LABEL_CREATED.name());
        return shipment;
    }

    @Override
    @Transactional
    public void updateTracking(Integer shipmentId, String trackingNumber) {
        // Actualizar tracking y estado
    }

    @Override
    @Transactional
    public void markDelivered(Integer shipmentId) {
        // Marcar como entregado y actualizar orden
    }
}
