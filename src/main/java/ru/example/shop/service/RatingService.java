package ru.example.shop.service;

import ru.example.shop.enums.RatingScale;
import ru.example.shop.model.Product;
import ru.example.shop.repository.ProductRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class RatingService {
    private final ProductRepository productRepository;
    private final ConcurrentHashMap<Long, List<Integer>> ratings = new ConcurrentHashMap<>();

    public RatingService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void rateProduct(Long productId, int rating) {
        if (!RatingScale.isValid(rating)) {
            throw new IllegalArgumentException("Оценка должна быть от 1 до 5");
        }

        ratings.compute(productId, (id, list) -> {
            if (list == null) list = new java.util.concurrent.CopyOnWriteArrayList<>();
            list.add(rating);
            return list;
        });

        // Пересчитываем средний рейтинг
        BigDecimal avg = calculateAverage(productId);
        productRepository.findById(productId)
                .ifPresent(p -> p.setAverageRating(avg));
    }

    private BigDecimal calculateAverage(Long productId) {
        List<Integer> list = ratings.get(productId);
        if (list == null || list.isEmpty()) return BigDecimal.ZERO;

        BigDecimal sum = list.stream()
                .map(BigDecimal::valueOf)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return sum.divide(BigDecimal.valueOf(list.size()), 2, RoundingMode.HALF_UP);
    }
}
