package com.store.motostore.controller;

import com.store.motostore.entity.catalog.Brand;
import com.store.motostore.entity.catalog.Category;
import com.store.motostore.entity.catalog.Product;
import com.store.motostore.entity.catalog.Sku;
import com.store.motostore.service.impl.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/catalog")
@RequiredArgsConstructor
public class CatalogController {
    
    private final CatalogService catalogService;

    @GetMapping("/brands")
    public ResponseEntity<List<Brand>> getActiveBrands() {
        return ResponseEntity.ok(catalogService.getActiveBrands());
    }

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getActiveCategories() {
        return ResponseEntity.ok(catalogService.getActiveCategories());
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts() {
        return ResponseEntity.ok(catalogService.getAllProducts());
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<Product> getProduct(@PathVariable Integer productId) {
        return ResponseEntity.ok(catalogService.getProductById(productId));
    }

    @GetMapping("/skus/{skuId}")
    public ResponseEntity<Sku> getSku(@PathVariable Integer skuId) {
        return ResponseEntity.ok(catalogService.getSkuById(skuId));
    }
}
