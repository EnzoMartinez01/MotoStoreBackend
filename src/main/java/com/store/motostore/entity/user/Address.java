package com.store.motostore.entity.user;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "t_address")
@Data
public class Address {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Integer id;

    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_address_user"))
    @ManyToOne(fetch = FetchType.LAZY)
    private User userId;

    @Column(name = "line_1", nullable = false, columnDefinition = "TEXT")
    private String line1;

    @Column(name = "line_2", columnDefinition = "TEXT")
    private String line2;

    @Column(name = "city", nullable = false, columnDefinition = "VARCHAR(255)")
    private String city;

    @Column(name = "country", nullable = false, columnDefinition = "VARCHAR(255)")
    private String country;

    @Column(name = "state", nullable = false, columnDefinition = "VARCHAR(255)")
    private String state;

    @Column(name = "zip", nullable = false, columnDefinition = "VARCHAR(255)")
    private String zip;

    @Column(name = "is_default", nullable = false, columnDefinition = "BIT")
    private Boolean isDefault;
}
