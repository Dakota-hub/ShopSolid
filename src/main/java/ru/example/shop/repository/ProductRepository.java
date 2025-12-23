package ru.example.shop.repository;

import ru.example.shop.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> findAll();

    Optional<Product> findById(Long id);

    void save(Product product);
}