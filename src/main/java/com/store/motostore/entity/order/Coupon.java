package com.store.motostore.entity.order;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_coupon")
@Data
public class Coupon {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @Column(name = "code", nullable = false, unique = true, columnDefinition = "VARCHAR(50)")
    private String code;

    @Column(name = "discount_type", nullable = false, columnDefinition = "VARCHAR(20)")
    private String discountType;

    @Column(name = "discount_value", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal discountValue;

    @Column(name = "valid_from", nullable = false, columnDefinition = "DATETIME")
    private LocalDateTime validFrom;

    @Column(name = "valid_to", nullable = false, columnDefinition = "DATETIME")
    private LocalDateTime validTo;

    @Column(name = "active", nullable = false, columnDefinition = "BIT")
    private Boolean active;
}
