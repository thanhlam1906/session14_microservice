package com.example.productservice.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final List<Map<String, Object>> products = new CopyOnWriteArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(3);

    public ProductController() {
        products.add(Map.of("id", 1L, "name", "Laptop", "price", 1500));
        products.add(Map.of("id", 2L, "name", "Mouse", "price", 25));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('PRODUCT_READ')")
    public List<Map<String, Object>> getAll() {
        return products;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('PRODUCT_CREATE')")
    public Map<String, Object> create(@RequestBody Map<String, Object> product) {
        long newId = idCounter.getAndIncrement();
        product.put("id", newId);
        products.add(product);
        return product;
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PRODUCT_DELETE')")
    public Map<String, Object> delete(@PathVariable Long id) {
        products.removeIf(p -> p.get("id").equals(id));
        return Map.of("message", "Deleted product " + id);
    }
}
