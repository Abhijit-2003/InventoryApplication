package com.abhi.inventory.controller;

import com.abhi.inventory.dto.ProductDTO;
import com.abhi.inventory.dto.ProductRequestDTO;
import com.abhi.inventory.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody ProductRequestDTO request) {
        ProductDTO created = service.createProduct(request);
        return ResponseEntity.created(URI.create("/api/products/" + created.getId())).body(created);
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAll() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getProduct(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> update(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO request) {
        return ResponseEntity.ok(service.updateProduct(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    // Stock endpoints
    @PostMapping("/{id}/increase")
    public ResponseEntity<ProductDTO> increaseStock(@PathVariable Long id, @RequestParam int amount) {
        return ResponseEntity.ok(service.increaseStock(id, amount));
    }

    @PostMapping("/{id}/decrease")
    public ResponseEntity<ProductDTO> decreaseStock(@PathVariable Long id, @RequestParam int amount) {
        return ResponseEntity.ok(service.decreaseStock(id, amount));
    }

    // Bonus: list products below threshold
    @GetMapping("/low-stock")
    public ResponseEntity<List<ProductDTO>> lowStockProducts() {
        return ResponseEntity.ok(service.getProductsBelowThreshold());
    }
}
