package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

	private final ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public Product create(Product product) {
		Product productToCreate = new Product(product);
		productToCreate.setId(null);
		return productRepository.save(productToCreate);
	}

	public List<Product> findAll() {
		return productRepository.findAll();
	}

	public Optional<Product> findById(Long id) {
		return productRepository.findById(id);
	}

	public Optional<Product> update(Long id, Product product) {
		if (!productRepository.existsById(id)) {
			return Optional.empty();
		}

		Product productToUpdate = new Product(product);
		productToUpdate.setId(id);
		return Optional.of(productRepository.save(productToUpdate));
	}

	public boolean delete(Long id) {
		if (!productRepository.existsById(id)) {
			return false;
		}

		productRepository.deleteById(id);
		return true;
	}
}
