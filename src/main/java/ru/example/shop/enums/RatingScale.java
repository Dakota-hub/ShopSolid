package ru.example.shop.enums;

import java.math.BigDecimal;

public enum RatingScale {
    ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5);

    private final int value;

    RatingScale(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static boolean isValid(int rating) {
        return rating >= ONE.value && rating <= FIVE.value;
    }

    public static BigDecimal toBigDecimal(int rating) {
        if (!isValid(rating)) {
            throw new IllegalArgumentException("Оценка должна быть от 1 до 5");
        }
        return new BigDecimal(rating);
    }
}