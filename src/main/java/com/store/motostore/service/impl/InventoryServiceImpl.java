package com.store.motostore.service.impl;

import com.store.motostore.exception.InsufficientStockException;
import com.store.motostore.entity.inventory.InventoryItem;
import com.store.motostore.repository.InventoryRepository;
import com.store.motostore.service.IInventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements IInventoryService {
    
    private final InventoryRepository inventoryRepository;

    @Override
    @Transactional
    public void reserveStock(Integer skuId, String warehouseCode, Integer quantity) {
        InventoryItem inventory = inventoryRepository
            .findBySkuIdAndWarehouseForUpdate(skuId, warehouseCode)
            .orElseThrow(() -> new InsufficientStockException("SKU not found in warehouse"));

        if (inventory.getAvailableQty() < quantity) {
            throw new InsufficientStockException("Insufficient stock");
        }

        inventory.setAvailableQty(inventory.getAvailableQty() - quantity);
        inventory.setReservedQty(inventory.getReservedQty() + quantity);
        inventory.setUpdatedAt(LocalDateTime.now());
        inventoryRepository.save(inventory);
    }

    @Override
    @Transactional
    public void releaseStock(Integer skuId, String warehouseCode, Integer quantity) {
        InventoryItem inventory = inventoryRepository
            .findBySkuIdAndWarehouseForUpdate(skuId, warehouseCode)
            .orElseThrow(() -> new RuntimeException("Inventory not found"));

        inventory.setAvailableQty(inventory.getAvailableQty() + quantity);
        inventory.setReservedQty(inventory.getReservedQty() - quantity);
        inventory.setUpdatedAt(LocalDateTime.now());
        inventoryRepository.save(inventory);
    }
}
