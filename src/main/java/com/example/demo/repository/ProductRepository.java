package com.example.demo.repository;

import com.example.demo.model.Product;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

	private final Map<Long, Product> products = new ConcurrentHashMap<>();
	private final AtomicLong nextId = new AtomicLong(1);

	public Product save(Product product) {
		Long id = product.getId();
		if (id == null) {
			id = nextId.getAndIncrement();
		}

		Product savedProduct = new Product(product);
		savedProduct.setId(id);
		products.put(id, savedProduct);
		return new Product(savedProduct);
	}

	public List<Product> findAll() {
		return products.values().stream()
				.sorted(Comparator.comparing(Product::getId))
				.map(Product::new)
				.toList();
	}

	public Optional<Product> findById(Long id) {
		return Optional.ofNullable(products.get(id)).map(Product::new);
	}

	public boolean existsById(Long id) {
		return products.containsKey(id);
	}

	public void deleteById(Long id) {
		products.remove(id);
	}
}
