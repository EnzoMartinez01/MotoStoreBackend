package com.store.motostore.entity.order;

import com.store.motostore.entity.catalog.Product;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "t_cart_item")
@Data
public class CartItem {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false, foreignKey = @ForeignKey(name = "fk_cartitem_cart"))
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, foreignKey = @ForeignKey(name = "fk_cartitem_product"))
    private Product product;

    @Column(name = "qty", nullable = false, columnDefinition = "INT")
    private Integer qty;

    @Column(name = "price_snapshot", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal priceSnapshot;
}
