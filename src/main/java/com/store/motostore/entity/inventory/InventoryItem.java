package com.store.motostore.entity.inventory;

import com.store.motostore.entity.catalog.Sku;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_inventory_item")
@Data
public class InventoryItem {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sku_id", nullable = false, foreignKey = @ForeignKey(name = "fk_inventory_sku"))
    private Sku sku;

    @Column(name = "warehouse_code", nullable = false, columnDefinition = "VARCHAR(50)")
    private String warehouseCode;

    @Column(name = "available_qty", nullable = false, columnDefinition = "INT")
    private Integer availableQty;

    @Column(name = "reserved_qty", nullable = false, columnDefinition = "INT")
    private Integer reservedQty;

    @Column(name = "min_qty_alert", columnDefinition = "INT")
    private Integer minQtyAlert;

    @Column(name = "updated_at", nullable = false, columnDefinition = "DATETIME")
    private LocalDateTime updatedAt;
}
