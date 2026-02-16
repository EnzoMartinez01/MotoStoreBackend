package com.store.motostore.entity.catalog;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "t_brand")
@Data
public class Brand {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @Column(name = "name", nullable = false, unique = true, columnDefinition = "VARCHAR(255)")
    private String name;

    @Column(name = "active", nullable = false, columnDefinition = "BIT")
    private Boolean active;
}
