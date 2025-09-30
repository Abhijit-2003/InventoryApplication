package com.abhi.inventory.service.impl;

import com.abhi.inventory.dto.ProductDTO;
import com.abhi.inventory.dto.ProductRequestDTO;
import com.abhi.inventory.entity.Product;
import com.abhi.inventory.exception.BadRequestException;
import com.abhi.inventory.exception.NotFoundException;
import com.abhi.inventory.repository.ProductRepository;
import com.abhi.inventory.service.ProductService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repo;
    private final ModelMapper mapper;

    public ProductServiceImpl(ProductRepository repo, ModelMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Override
    public ProductDTO createProduct(ProductRequestDTO request) {
        Product p = mapper.map(request, Product.class);
        if (p.getStockQuantity() == null) p.setStockQuantity(0);
        if (p.getLowStockThreshold() == null) p.setLowStockThreshold(0);
        Product saved = repo.save(p);
        return mapper.map(saved, ProductDTO.class);
    }

    @Override
    public ProductDTO getProduct(Long id) {
        Product p = repo.findById(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));
        return mapper.map(p, ProductDTO.class);
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        return repo.findAll().stream().map(p -> mapper.map(p, ProductDTO.class)).collect(Collectors.toList());
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductRequestDTO request) {
        Product p = repo.findById(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));

        // Update fields (only allow stock if not negative)
        if (request.getName() != null) p.setName(request.getName());
        if (request.getDescription() != null) p.setDescription(request.getDescription());
        if (request.getStockQuantity() != null) {
            if (request.getStockQuantity() < 0) throw new BadRequestException("Stock quantity cannot be negative");
            p.setStockQuantity(request.getStockQuantity());
        }
        if (request.getLowStockThreshold() != null) {
            if (request.getLowStockThreshold() < 0) throw new BadRequestException("lowStockThreshold cannot be negative");
            p.setLowStockThreshold(request.getLowStockThreshold());
        }

        Product updated = repo.save(p);
        return mapper.map(updated, ProductDTO.class);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("Product with id " + id + " not found");
        repo.deleteById(id);
    }

    @Override
    public ProductDTO increaseStock(Long id, int amount) {
        if (amount <= 0) throw new BadRequestException("Increase amount must be positive");
        Product p = repo.findById(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));
        p.setStockQuantity(p.getStockQuantity() + amount);
        Product saved = repo.save(p);
        return mapper.map(saved, ProductDTO.class);
    }

    @Override
    public ProductDTO decreaseStock(Long id, int amount) {
        if (amount <= 0) throw new BadRequestException("Decrease amount must be positive");
        Product p = repo.findById(id).orElseThrow(() -> new NotFoundException("Product with id " + id + " not found"));
        if (p.getStockQuantity() < amount) {
            throw new BadRequestException("Insufficient stock. Available: " + p.getStockQuantity() + ", requested: " + amount);
        }
        p.setStockQuantity(p.getStockQuantity() - amount);
        Product saved = repo.save(p);
        return mapper.map(saved, ProductDTO.class);
    }

    @Override
    public List<ProductDTO> getProductsBelowThreshold() {
        // find all products where stockQuantity < lowStockThreshold
        return repo.findAll().stream()
                .filter(p -> p.getStockQuantity() < p.getLowStockThreshold())
                .map(p -> mapper.map(p, ProductDTO.class)).collect(Collectors.toList());
    }
}
