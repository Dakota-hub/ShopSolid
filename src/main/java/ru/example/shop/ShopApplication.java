package ru.example.shop;

import ru.example.shop.model.Product;
import ru.example.shop.repository.InMemoryProductRepository;
import ru.example.shop.repository.ProductRepository;
import ru.example.shop.service.CatalogService;
import ru.example.shop.service.RatingService;
import ru.example.shop.ui.InputHandler;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ShopApplication {
    public static void main(String[] args) {
        ProductRepository productRepo = new InMemoryProductRepository();
        CatalogService catalog = new CatalogService(productRepo);
        RatingService ratingService = new RatingService(productRepo);
        InputHandler input = new InputHandler(new Scanner(System.in));

        System.out.println("🛒 Добро пожаловать в CleanShop! (Maven + Java 17)\n");

        boolean running = true;
        while (running) {
            System.out.println("=== Меню ===");
            System.out.println("1. Показать все товары");
            System.out.println("2. Поиск по названию/бренду");
            System.out.println("3. Фильтр по цене");
            System.out.println("4. Оценить товар");
            System.out.println("0. Выйти");
            int choice = input.readInt("Ваш выбор: ");

            switch (choice) {
                case 1 -> showAll(catalog);
                case 2 -> search(catalog, input);
                case 3 -> filterByPrice(catalog, input);
                case 4 -> {
                    long id = input.readLong("ID товара: ");
                    int rating = input.readInt("Оценка (1–5): ");
                    ratingService.rateProduct(id, rating);
                    System.out.println("Оценка сохранена!");
                }
                case 0 -> {
                    running = false;
                    System.out.println("До встречи!");
                }
                default -> System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showAll(CatalogService catalog) {
        System.out.println("\n--- Все товары ---");
        catalog.getProducts().forEach(System.out::println);
    }

    private static void search(CatalogService catalog, InputHandler input) {
        String keyword = input.readString("Введите ключевое слово: ");
        List<Product> results = catalog.search(keyword);
        System.out.println("\n--- Результаты поиска ---");
        if (results.isEmpty()) {
            System.out.println("Ничего не найдено.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void filterByPrice(CatalogService catalog, InputHandler input) {
        BigDecimal min = input.readBigDecimal("Мин. цена (Enter — без ограничения): ", true);
        BigDecimal max = input.readBigDecimal("Макс. цена (Enter — без ограничения): ", true);
        List<Product> results = catalog.filterByPrice(min, max);
        System.out.println("\n--- Фильтр по цене ---");
        if (results.isEmpty()) {
            System.out.println("Ничего не найдено.");
        } else {
            results.forEach(System.out::println);
        }
    }
}