package com.abhi.inventory.service;

import com.abhi.inventory.dto.ProductDTO;
import com.abhi.inventory.dto.ProductRequestDTO;

import java.util.List;

public interface ProductService {
    ProductDTO createProduct(ProductRequestDTO request);
    ProductDTO getProduct(Long id);
    List<ProductDTO> getAllProducts();
    ProductDTO updateProduct(Long id, ProductRequestDTO request);
    void deleteProduct(Long id);

    ProductDTO increaseStock(Long id, int amount);
    ProductDTO decreaseStock(Long id, int amount);

    List<ProductDTO> getProductsBelowThreshold();
}
