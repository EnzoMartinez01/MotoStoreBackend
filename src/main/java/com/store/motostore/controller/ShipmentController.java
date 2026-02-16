package com.store.motostore.controller;

import com.store.motostore.entity.order.Shipment;
import com.store.motostore.service.IShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shipments")
@RequiredArgsConstructor
public class ShipmentController {
    
    private final IShipmentService shipmentService;

    @PostMapping
    public ResponseEntity<Shipment> createShipment(@RequestParam Integer orderId, 
                                                    @RequestParam String carrier, 
                                                    @RequestParam String serviceLevel) {
        return ResponseEntity.ok(shipmentService.createShipment(orderId, carrier, serviceLevel));
    }

    @PutMapping("/{shipmentId}/tracking")
    public ResponseEntity<Void> updateTracking(@PathVariable Integer shipmentId, @RequestParam String trackingNumber) {
        shipmentService.updateTracking(shipmentId, trackingNumber);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{shipmentId}/delivered")
    public ResponseEntity<Void> markDelivered(@PathVariable Integer shipmentId) {
        shipmentService.markDelivered(shipmentId);
        return ResponseEntity.ok().build();
    }
}
