package com.store.motostore.entity.catalog;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "t_sku")
@Data
public class Sku {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false, foreignKey = @ForeignKey(name = "fk_sku_product"))
    private Product product;

    @Column(name = "sku_code", nullable = false, unique = true, columnDefinition = "VARCHAR(100)")
    private String skuCode;

    @Column(name = "attributes_json", columnDefinition = "TEXT")
    private String attributesJson;

    @Column(name = "weight_kg", columnDefinition = "DECIMAL(10,2)")
    private BigDecimal weightKg;

    @Column(name = "length_cm", columnDefinition = "DECIMAL(10,2)")
    private BigDecimal lengthCm;

    @Column(name = "width_cm", columnDefinition = "DECIMAL(10,2)")
    private BigDecimal widthCm;

    @Column(name = "height_cm", columnDefinition = "DECIMAL(10,2)")
    private BigDecimal heightCm;

    @Column(name = "base_price", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal basePrice;

    @Column(name = "currency", nullable = false, columnDefinition = "VARCHAR(3)")
    private String currency;

    @Column(name = "active", nullable = false, columnDefinition = "BOOLEAN")
    private Boolean active;
}
