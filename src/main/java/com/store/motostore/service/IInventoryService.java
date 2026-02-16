package com.store.motostore.service;

public interface IInventoryService {
    void reserveStock(Integer skuId, String warehouseCode, Integer quantity);
    void releaseStock(Integer skuId, String warehouseCode, Integer quantity);
}
