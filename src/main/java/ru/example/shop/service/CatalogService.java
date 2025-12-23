package ru.example.shop.service;

import ru.example.shop.model.Product;
import ru.example.shop.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CatalogService {
    private final ProductRepository productRepository;

    public CatalogService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public List<Product> search(String keyword) {
        String lower = keyword.toLowerCase();
        return filter(p ->
                p.getName().toLowerCase().contains(lower) ||
                        p.getBrand().toLowerCase().contains(lower)
        );
    }

    public List<Product> filterByPrice(BigDecimal min, BigDecimal max) {
        return filter(p -> {
            BigDecimal price = p.getPrice();
            boolean aboveMin = (min == null) || price.compareTo(min) >= 0;
            boolean belowMax = (max == null) || price.compareTo(max) <= 0;
            return aboveMin && belowMax;
        });
    }

    private List<Product> filter(Predicate<Product> predicate) {
        return productRepository.findAll().stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
}