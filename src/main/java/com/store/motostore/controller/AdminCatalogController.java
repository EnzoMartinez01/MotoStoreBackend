package com.store.motostore.controller;

import com.store.motostore.entity.catalog.Brand;
import com.store.motostore.entity.catalog.Category;
import com.store.motostore.entity.catalog.Product;
import com.store.motostore.entity.catalog.Sku;
import com.store.motostore.service.impl.CatalogService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/catalog")
@PreAuthorize("hasRole('ADMIN')")
public class AdminCatalogController {
    private final CatalogService catalogService;

    public AdminCatalogController(CatalogService catalogService) {
        this.catalogService = catalogService;
    }

    // Brand endpoints
    @PostMapping("/brands")
    public ResponseEntity<Brand> createBrand(@RequestBody Brand brand) {
        return ResponseEntity.ok(catalogService.createBrand(brand));
    }

    @PutMapping("/brands/{id}")
    public ResponseEntity<Brand> updateBrand(@PathVariable Integer id, @RequestBody Brand brand) {
        return ResponseEntity.ok(catalogService.updateBrand(id, brand));
    }

    @GetMapping("/brands")
    public ResponseEntity<List<Brand>> getAllBrands() {
        return ResponseEntity.ok(catalogService.getAllBrands());
    }

    // Category endpoints
    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        return ResponseEntity.ok(catalogService.createCategory(category));
    }

    @PutMapping("/categories/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Integer id, @RequestBody Category category) {
        return ResponseEntity.ok(catalogService.updateCategory(id, category));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(catalogService.getAllCategories());
    }

    // Product endpoints
    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(catalogService.createProduct(product));
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Integer id, @RequestBody Product product) {
        return ResponseEntity.ok(catalogService.updateProduct(id, product));
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(catalogService.getAllProducts());
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id) {
        return ResponseEntity.ok(catalogService.getProductById(id));
    }

    // SKU endpoints
    @PostMapping("/skus")
    public ResponseEntity<Sku> createSku(@RequestBody Sku sku) {
        return ResponseEntity.ok(catalogService.createSku(sku));
    }

    @PutMapping("/skus/{id}")
    public ResponseEntity<Sku> updateSku(@PathVariable Integer id, @RequestBody Sku sku) {
        return ResponseEntity.ok(catalogService.updateSku(id, sku));
    }

    @GetMapping("/skus")
    public ResponseEntity<List<Sku>> getAllSkus() {
        return ResponseEntity.ok(catalogService.getAllSkus());
    }

    @GetMapping("/skus/{id}")
    public ResponseEntity<Sku> getSkuById(@PathVariable Integer id) {
        return ResponseEntity.ok(catalogService.getSkuById(id));
    }
}
