package com.store.motostore.repository;

import com.store.motostore.entity.order.Cart;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Integer> {
    Optional<Cart> findByUserIdAndStatus(Integer userId, String status);
}
