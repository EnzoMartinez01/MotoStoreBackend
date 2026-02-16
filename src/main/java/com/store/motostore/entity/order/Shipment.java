package com.store.motostore.entity.order;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_shipment")
@Data
public class Shipment {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false, foreignKey = @ForeignKey(name = "fk_shipment_order"))
    private Order order;

    @Column(name = "carrier", nullable = false, columnDefinition = "VARCHAR(100)")
    private String carrier;

    @Column(name = "service_level", nullable = false, columnDefinition = "VARCHAR(50)")
    private String serviceLevel;

    @Column(name = "tracking_number", columnDefinition = "VARCHAR(100)")
    private String trackingNumber;

    @Column(name = "status", nullable = false, columnDefinition = "VARCHAR(20)")
    private String status;

    @Column(name = "shipped_at", columnDefinition = "DATETIME")
    private LocalDateTime shippedAt;

    @Column(name = "delivered_at", columnDefinition = "DATETIME")
    private LocalDateTime deliveredAt;
}
