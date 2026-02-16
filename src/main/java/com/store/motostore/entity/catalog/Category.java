package com.store.motostore.entity.catalog;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "t_category")
@Data
public class Category {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @Column(name = "name", nullable = false, unique = true, columnDefinition = "VARCHAR(255)")
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, columnDefinition = "VARCHAR(50)")
    private CategoryType type;

    @Column(name = "active", nullable = false, columnDefinition = "BIT")
    private Boolean active;
}
