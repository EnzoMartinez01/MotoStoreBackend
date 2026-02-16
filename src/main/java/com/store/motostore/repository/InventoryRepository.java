package com.store.motostore.repository;

import com.store.motostore.entity.inventory.InventoryItem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import jakarta.persistence.LockModeType;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<InventoryItem, Integer> {
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT i FROM InventoryItem i WHERE i.sku.id = :skuId AND i.warehouseCode = :warehouseCode")
    Optional<InventoryItem> findBySkuIdAndWarehouseForUpdate(Integer skuId, String warehouseCode);
}
