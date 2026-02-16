package com.store.motostore.entity.user;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "t_roles")
@Data
public class Roles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
}
