package ru.example.shop.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {
    private final Long id;
    private final String name;
    private final BigDecimal price;
    private final String brand;
    private BigDecimal averageRating;

    public Product(Long id, String name, BigDecimal price, String brand) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.price = Objects.requireNonNull(price, "price must not be null");
        this.brand = Objects.requireNonNull(brand, "brand must not be null");
        this.averageRating = BigDecimal.ZERO;
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getBrand() {
        return brand;
    }

    public BigDecimal getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(BigDecimal averageRating) {
        this.averageRating = averageRating;
    }

    @Override
    public String toString() {
        return String.format("%d | %s | %s ₽ | ★ %.2f", id, name, price, averageRating);
    }
}