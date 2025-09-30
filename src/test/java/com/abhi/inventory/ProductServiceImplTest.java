package com.abhi.inventory;

import com.abhi.inventory.dto.ProductDTO;
import com.abhi.inventory.entity.Product;
import com.abhi.inventory.exception.BadRequestException;
import com.abhi.inventory.exception.NotFoundException;
import com.abhi.inventory.repository.ProductRepository;
import com.abhi.inventory.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional // rollback after each test so DB stays clean
class ProductServiceImplTest {

    @Autowired
    private ProductService service;

    @Autowired
    private ProductRepository repo;

    @Test
    void increaseStock_success() {
        Product product = new Product();
        product.setName("Test Product");
        product.setDescription("Sample");
        product.setStockQuantity(10);
        product = repo.save(product);

        ProductDTO dto = service.increaseStock(product.getId(), 5);

        assertEquals(15, dto.getStockQuantity());
    }

    @Test
    void increaseStock_invalidAmount() {
        Product product = new Product();
        product.setName("Invalid Product");
        product.setDescription("Sample");
        product.setStockQuantity(10);
        product = repo.save(product);

        Product finalProduct = product;
        assertThrows(BadRequestException.class, () -> service.increaseStock(finalProduct.getId(), 0));
    }

    @Test
    void decreaseStock_success() {
        Product product = new Product();
        product.setName("Decrease Product");
        product.setDescription("Sample");
        product.setStockQuantity(10);
        product = repo.save(product);

        ProductDTO dto = service.decreaseStock(product.getId(), 4);

        assertEquals(6, dto.getStockQuantity());
    }

    @Test
    void decreaseStock_insufficient() {
        Product product = new Product();
        product.setName("Low Stock Product");
        product.setDescription("Sample");
        product.setStockQuantity(3);
        product = repo.save(product);

        Product finalProduct = product;
        BadRequestException ex = assertThrows(
                BadRequestException.class,
                () -> service.decreaseStock(finalProduct.getId(), 5)
        );
        assertTrue(ex.getMessage().contains("Insufficient stock"));
    }

    @Test
    void operations_productNotFound() {
        assertThrows(NotFoundException.class, () -> service.increaseStock(999L, 1));
        assertThrows(NotFoundException.class, () -> service.decreaseStock(999L, 1));
    }
}
