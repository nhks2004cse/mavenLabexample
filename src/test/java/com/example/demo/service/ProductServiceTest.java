package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductServiceTest {

	private ProductService productService;

	@BeforeEach
	void setUp() {
		productService = new ProductService(new ProductRepository());
	}

	@Test
	void createAssignsIdAndStoresProduct() {
		Product createdProduct = productService.create(
				new Product(null, "Keyboard", "Mechanical keyboard", new BigDecimal("12500.00"), 8));

		assertNotNull(createdProduct.getId());
		assertEquals("Keyboard", productService.findById(createdProduct.getId()).orElseThrow().getName());
	}

	@Test
	void updateReturnsUpdatedProductWhenProductExists() {
		Product createdProduct = productService.create(
				new Product(null, "Mouse", "Wireless mouse", new BigDecimal("4500.00"), 12));

		Product updatedProduct = productService.update(createdProduct.getId(),
				new Product(null, "Mouse", "Ergonomic wireless mouse", new BigDecimal("5000.00"), 10)).orElseThrow();

		assertEquals(createdProduct.getId(), updatedProduct.getId());
		assertEquals("Ergonomic wireless mouse", updatedProduct.getDescription());
		assertEquals(10, updatedProduct.getQuantity());
	}

	@Test
	void updateReturnsEmptyWhenProductDoesNotExist() {
		assertTrue(productService.update(999L,
				new Product(null, "Monitor", "24 inch monitor", new BigDecimal("35000.00"), 3)).isEmpty());
	}

	@Test
	void deleteRemovesExistingProduct() {
		Product createdProduct = productService.create(
				new Product(null, "Headset", "USB headset", new BigDecimal("6500.00"), 5));

		assertTrue(productService.delete(createdProduct.getId()));
		assertFalse(productService.findById(createdProduct.getId()).isPresent());
	}

	@Test
	void deleteReturnsFalseWhenProductDoesNotExist() {
		assertFalse(productService.delete(999L));
	}
}
