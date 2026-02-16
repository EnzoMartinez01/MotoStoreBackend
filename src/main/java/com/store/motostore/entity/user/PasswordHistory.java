package com.store.motostore.entity.user;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "dbo_passwordHistory")
@Data

public class PasswordHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String password;

    @ManyToOne(fetch = FetchType.LAZY)
    private User users;

    @Column(nullable = false)
    private LocalDateTime date_change = LocalDateTime.now();

}
