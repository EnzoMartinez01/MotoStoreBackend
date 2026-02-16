package com.store.motostore.repository;

import com.store.motostore.entity.catalog.Sku;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SkuRepository extends JpaRepository<Sku, Integer> {
    Optional<Sku> findBySkuCode(String skuCode);
}
