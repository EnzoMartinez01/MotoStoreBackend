package com.store.motostore.service.impl;

import com.store.motostore.entity.catalog.Brand;
import com.store.motostore.entity.catalog.Category;
import com.store.motostore.entity.catalog.Product;
import com.store.motostore.entity.catalog.Sku;
import com.store.motostore.repository.BrandRepository;
import com.store.motostore.repository.CategoryRepository;
import com.store.motostore.repository.ProductRepository;
import com.store.motostore.repository.SkuRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CatalogService {
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final SkuRepository skuRepository;

    public CatalogService(BrandRepository brandRepository, CategoryRepository categoryRepository,
                          ProductRepository productRepository, SkuRepository skuRepository) {
        this.brandRepository = brandRepository;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
        this.skuRepository = skuRepository;
    }

    // Brand operations
    @Transactional
    public Brand createBrand(Brand brand) {
        brand.setActive(true);
        return brandRepository.save(brand);
    }

    @Transactional
    public Brand updateBrand(Integer id, Brand brand) {
        Brand existing = brandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Brand not found"));
        existing.setName(brand.getName());
        existing.setActive(brand.getActive());
        return brandRepository.save(existing);
    }

    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }

    public List<Brand> getActiveBrands() {
        return brandRepository.findByActiveTrue();
    }

    // Category operations
    @Transactional
    public Category createCategory(Category category) {
        category.setActive(true);
        return categoryRepository.save(category);
    }

    @Transactional
    public Category updateCategory(Integer id, Category category) {
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        existing.setName(category.getName());
        existing.setActive(category.getActive());
        return categoryRepository.save(existing);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public List<Category> getActiveCategories() {
        return categoryRepository.findByActiveTrue();
    }

    // Product operations
    @Transactional
    public Product createProduct(Product product) {
        product.setActive(true);
        return productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(Integer id, Product product) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setType(product.getType());
        existing.setCategory(product.getCategory());
        existing.setBrand(product.getBrand());
        existing.setActive(product.getActive());
        return productRepository.save(existing);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // SKU operations
    @Transactional
    public Sku createSku(Sku sku) {
        sku.setActive(true);
        return skuRepository.save(sku);
    }

    @Transactional
    public Sku updateSku(Integer id, Sku sku) {
        Sku existing = skuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SKU not found"));
        existing.setSkuCode(sku.getSkuCode());
        existing.setProduct(sku.getProduct());
        existing.setActive(sku.getActive());
        return skuRepository.save(existing);
    }

    public List<Sku> getAllSkus() {
        return skuRepository.findAll();
    }

    public Sku getSkuById(Integer id) {
        return skuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("SKU not found"));
    }
}
