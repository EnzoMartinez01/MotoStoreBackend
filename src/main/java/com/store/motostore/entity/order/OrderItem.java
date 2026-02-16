package com.store.motostore.entity.order;

import com.store.motostore.entity.catalog.Sku;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "t_order_item")
@Data
public class OrderItem {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false, foreignKey = @ForeignKey(name = "fk_orderitem_order"))
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sku_id", nullable = false, foreignKey = @ForeignKey(name = "fk_orderitem_sku"))
    private Sku sku;

    @Column(name = "qty", nullable = false, columnDefinition = "INT")
    private Integer qty;

    @Column(name = "unit_price", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal unitPrice;

    @Column(name = "line_total", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal lineTotal;
}
