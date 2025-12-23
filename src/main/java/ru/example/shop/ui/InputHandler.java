package ru.example.shop.ui;

import java.math.BigDecimal;
import java.util.Scanner;

public class InputHandler {
    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.next();
    }

    public int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("⚠Введите целое число.");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public long readLong(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextLong()) {
            System.out.println("Введите целое число.");
            scanner.next();
        }
        return scanner.nextLong();
    }

    public BigDecimal readBigDecimal(String prompt, boolean allowNull) {
        System.out.print(prompt);
        String input = scanner.next();
        if (allowNull && input.isEmpty()) return null;
        try {
            return new BigDecimal(input);
        } catch (NumberFormatException e) {
            System.out.println("⚠Неверный формат числа.");
            return readBigDecimal(prompt, allowNull);
        }
    }
}