package com.store.motostore.entity.order;

import com.store.motostore.entity.user.Address;
import com.store.motostore.entity.user.User;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_order")
@Data
public class Order {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_order_user"))
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipping_address_id", nullable = false, foreignKey = @ForeignKey(name = "fk_order_address"))
    private Address shippingAddress;

    @Column(name = "status", nullable = false, columnDefinition = "VARCHAR(20)")
    private String status;

    @Column(name = "subtotal", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal subtotal;

    @Column(name = "shipping_cost", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal shippingCost;

    @Column(name = "discount_total", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal discountTotal;

    @Column(name = "total", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal total;

    @Column(name = "currency", nullable = false, columnDefinition = "VARCHAR(3)")
    private String currency;

    @Column(name = "coupon_code", columnDefinition = "VARCHAR(50)")
    private String couponCode;

    @Column(name = "created_at", nullable = false, columnDefinition = "DATETIME")
    private LocalDateTime createdAt;
}
