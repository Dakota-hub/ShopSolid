package ru.example.shop.repository;

import ru.example.shop.model.Product;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> storage = new ConcurrentHashMap<>();
    private long nextId = 1;

    public InMemoryProductRepository() {
        save(new Product(nextId++, "Java. Полное руководство", new BigDecimal("1299"), "Герберт Шилдт"));
        save(new Product(nextId++, "Клавиатура MX Keys", new BigDecimal("8990"), "Logitech"));
        save(new Product(nextId++, "Кофеварка", new BigDecimal("5490"), "Bosch"));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public void save(Product product) {
        storage.put(product.getId(), product);
    }
}