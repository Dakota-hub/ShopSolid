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

    public static final int MIN_RATING = 1;
    public static final int MAX_RATING = 5;
    
    public static boolean isValid(int rating) {
        return rating >= MIN_RATING && rating <= MAX_RATING;
    }

    public static BigDecimal toBigDecimal(int rating) {
        if (!isValid(rating)) {
            throw new IllegalArgumentException("Оценка должна быть от " + MIN_RATING + "  до " + MAX_RATING);
        }
        return new BigDecimal(rating);
    }
}
