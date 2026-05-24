package com.pizzeria;

import com.pizzeria.auth.*;
import com.pizzeria.model.*;
import com.pizzeria.pricing.*;
import com.pizzeria.components.*;
import com.pizzeria.discount.*;
import com.pizzeria.singleton.DiscountSystem;
import com.pizzeria.config.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.*;


public class Main2 {


    private static User currentUser = null;
    private static List<Order> allOrders = new ArrayList<>();
    private static Order currentOrder = null;

    public static void main(String[] args) {
        System.out.println("===== ЛР2: Spring IoC / DI / AOP для пиццерии =====\n");

        System.out.println("[SPRING] Инициализация ApplicationContext...\n");
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfig.class);

        System.out.println("\n[SPRING] ApplicationContext инициализирован.");
        System.out.println("[SPRING] Все зависимости внедрены через DI.\n");
        System.out.println("=".repeat(50) + "\n");

        OrderService orderService           = context.getBean(OrderService.class);
        ComponentService componentService   = context.getBean(ComponentService.class);
        UserService userService             = context.getBean(UserService.class);
        DiscountManager discountManager     = context.getBean(DiscountManager.class);
        PricingStrategy pricingStrategy     = context.getBean(PricingStrategy.class);
        PizzaMenu pizzaMenu                 = context.getBean(PizzaMenu.class);
        DoughManager doughManager           = context.getBean(DoughManager.class);
        SauceManager sauceManager           = context.getBean(SauceManager.class);
        IngredientManager ingredientManager = context.getBean(IngredientManager.class);
        BeverageManager beverageManager     = context.getBean(BeverageManager.class);
        DiscountSystem discountSystem       = context.getBean(DiscountSystem.class);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            currentUser = null;

            while (currentUser == null) {
                displayAuthMenu();
                int choice = readInt(scanner);
                switch (choice) {
                    case 1 -> loginAsAdmin(scanner, userService);
                    case 2 -> loginAsUser(scanner, userService);
                    case 3 -> { running = false; }
                    default -> System.out.println("Неверный выбор.");
                }
                if (!running) break;
            }

            if (!running) break;

            boolean inMenu = true;
            while (inMenu) {
                displayMainMenu(currentUser);
                int choice = readInt(scanner);

                if (currentUser.getRole() == UserRole.ADMIN) {
                    switch (choice) {
                        case 1 -> editPrices(scanner, ingredientManager, beverageManager);
                        case 2 -> manageComponents(scanner, componentService);
                        case 3 -> viewDiscountInfo(discountSystem);
                        case 4 -> { inMenu = false; }
                        default -> System.out.println("Неверный выбор.");
                    }
                } else {
                    switch (choice) {
                        case 1 -> createOrder(scanner, orderService, pizzaMenu,
                                doughManager, sauceManager, ingredientManager, beverageManager);
                        case 2 -> applyDiscount(scanner, orderService, discountManager);
                        case 3 -> trackOrderStatus(scanner);
                        case 4 -> { inMenu = false; }
                        default -> System.out.println("Неверный выбор.");
                    }
                }
            }
        }

        scanner.close();
        System.out.println("\nСпасибо за использование пиццерии!");

        context.close();
    }


    private static void displayAuthMenu() {
        System.out.println("\n===== ВХОД =====");
        System.out.println("1. Войти как администратор");
        System.out.println("2. Войти как пользователь");
        System.out.println("3. Выход");
        System.out.print("Выберите: ");
    }

    private static void displayMainMenu(User user) {
        System.out.println("\n===== ГЛАВНОЕ МЕНЮ (" + user.getRole().getDescription() + ") =====");
        if (user.getRole() == UserRole.ADMIN) {
            System.out.println("1. Редактировать цены ингредиентов/напитков");
            System.out.println("2. Управление компонентами (добавить ингредиент)");
            System.out.println("3. Просмотр информации о скидках");
            System.out.println("4. Выйти из аккаунта");
        } else {
            System.out.println("1. Создать заказ");
            System.out.println("2. Применить промокод к текущему заказу");
            System.out.println("3. Отследить статус заказа");
            System.out.println("4. Выйти из аккаунта");
        }
        System.out.print("Выберите: ");
    }


    private static void loginAsAdmin(Scanner scanner, UserService userService) {
        System.out.print("Логин: ");
        String username = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();

        User user = userService.authenticate(username, password);
        if (user != null && user.getRole() == UserRole.ADMIN) {
            currentUser = user;
            System.out.println("Добро пожаловать, администратор " + username + "!");
        } else {
            System.out.println("Ошибка: неверные данные или нет прав администратора.");
        }
    }

    private static void loginAsUser(Scanner scanner, UserService userService) {
        System.out.print("Логин: ");
        String username = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();

        User user = userService.authenticate(username, password);
        if (user != null && user.getRole() == UserRole.CUSTOMER) {
            currentUser = user;
            System.out.println("Добро пожаловать, " + username + "!");
        } else {
            System.out.println("Ошибка: неверные данные или нет прав пользователя.");
        }
    }


    private static void editPrices(Scanner scanner, IngredientManager ingredientManager,
                                    BeverageManager beverageManager) {
        System.out.println("\n===== РЕДАКТИРОВАНИЕ ЦЕН =====");
        System.out.println("1. Ингредиенты");
        System.out.println("2. Напитки");
        System.out.print("Выберите: ");
        int choice = readInt(scanner);

        if (choice == 1) {
            ingredientManager.listAll();
            System.out.print("Введите номер ингредиента для изменения цены: ");
            int idx = readInt(scanner) - 1;
            PizzaIngredient ing = ingredientManager.getIngredientByIndex(idx);
            if (ing != null) {
                System.out.print("Новая цена для \"" + ing.getName() + "\": ");
                double newPrice = readDouble(scanner);
                ing.setPrice(newPrice);
                System.out.println("Цена обновлена: " + ing.getName() + " → " + newPrice + " ₽");
            } else {
                System.out.println("Ингредиент не найден.");
            }
        } else if (choice == 2) {
            beverageManager.listAll();
            System.out.print("Введите номер напитка для изменения цены: ");
            int idx = readInt(scanner) - 1;
            Beverage bev = beverageManager.getBeverageByIndex(idx);
            if (bev != null) {
                System.out.print("Новая цена для \"" + bev.getName() + "\": ");
                double newPrice = readDouble(scanner);
                bev.setPrice(newPrice);
                System.out.println("Цена обновлена: " + bev.getName() + " → " + newPrice + " ₽");
            } else {
                System.out.println("Напиток не найден.");
            }
        }
    }

    private static void manageComponents(Scanner scanner, ComponentService componentService) {
        System.out.println("\n===== УПРАВЛЕНИЕ КОМПОНЕНТАМИ =====");
        componentService.listAllComponents();
        System.out.print("\nДобавить новый ингредиент? (1 - да, 0 - нет): ");
        if (readInt(scanner) == 1) {
            System.out.print("Название: ");
            String name = scanner.nextLine();
            System.out.print("Цена: ");
            double price = readDouble(scanner);
            System.out.print("Калории: ");
            double calories = readDouble(scanner);
            componentService.addIngredient(name, price, calories);
            System.out.println("Ингредиент \"" + name + "\" успешно добавлен.");
        }
    }

    private static void viewDiscountInfo(DiscountSystem discountSystem) {
        System.out.println("\n===== ИНФОРМАЦИЯ О СКИДКАХ =====");
        System.out.println(discountSystem.getDiscountInfo());
    }

    private static void createOrder(Scanner scanner,
                                     OrderService orderService,
                                     PizzaMenu pizzaMenu,
                                     DoughManager doughManager,
                                     SauceManager sauceManager,
                                     IngredientManager ingredientManager,
                                     BeverageManager beverageManager) {
        System.out.println("\n===== СОЗДАНИЕ ЗАКАЗА =====");
        System.out.print("Ваше имя: ");
        String name = scanner.nextLine();
        System.out.print("Адрес доставки: ");
        String address = scanner.nextLine();

        currentOrder = orderService.createOrder(name, address);

        System.out.println("Заказ создан с ID: " + currentOrder.getOrderId());

        boolean addingItems = true;
        while (addingItems) {
            System.out.println("\n1. Добавить пиццу из меню");
            System.out.println("2. Собрать свою пиццу");
            System.out.println("3. Завершить заказ");
            System.out.print("Выберите: ");
            int choice = readInt(scanner);

            if (choice == 1) {
                pizzaMenu.displayMenu();
                System.out.print("Выберите пиццу: ");
                int pizzaIdx = readInt(scanner) - 1;
                BasePizza pizza = pizzaMenu.getPizzaByIndex(pizzaIdx);
                if (pizza != null) {
                    currentOrder.addPizza(pizza);
                    System.out.println("Добавлена: " + pizza.getDescription() + " — " + pizza.getPrice() + " ₽");
                } else {
                    System.out.println("Пицца не найдена.");
                }
            } else if (choice == 2) {
                doughManager.displayMenu();
                System.out.print("Выберите тесто: ");
                int doughIdx = readInt(scanner) - 1;
                var dough = doughManager.getDoughByIndex(doughIdx);

                sauceManager.displayMenu();
                System.out.print("Выберите соус: ");
                int sauceIdx = readInt(scanner) - 1;
                var sauce = sauceManager.getSauceByIndex(sauceIdx);

                double customPrice = 200;
                String description = "Своя пицца";
                if (dough != null) { customPrice += dough.getPrice(); description += " [" + dough.getName() + "]"; }
                if (sauce != null) { customPrice += sauce.getPrice(); description += " [" + sauce.getName() + "]"; }

                ingredientManager.displayMenu();
                System.out.println("Добавляйте ингредиенты (0 — готово):");
                List<String> addedIngredients = new ArrayList<>();
                while (true) {
                    System.out.print("Ингредиент: ");
                    int ingIdx = readInt(scanner) - 1;
                    if (ingIdx == -1) break;
                    var ing = ingredientManager.getIngredientByIndex(ingIdx);
                    if (ing != null) {
                        customPrice += ing.getPrice();
                        addedIngredients.add(ing.getName());
                        System.out.println("Добавлен: " + ing.getName());
                    }
                }

                BasePizza customPizza = new BasePizza(description + " " + addedIngredients, customPrice);
                currentOrder.addPizza(customPizza);
                System.out.println("Своя пицца добавлена в заказ. Цена: " + customPrice + " ₽");

            } else if (choice == 3) {
                addingItems = false;
            }
        }

        beverageManager.displayMenu();
        System.out.print("Добавить напиток? (номер или 0): ");
        int bevIdx = readInt(scanner) - 1;
        if (bevIdx >= 0) {
            Beverage bev = beverageManager.getBeverageByIndex(bevIdx);
            if (bev != null) {
                currentOrder.setTotalPrice(currentOrder.getTotalPrice() + bev.getPrice());
                System.out.println("Напиток добавлен: " + bev.getName() + " — " + bev.getPrice() + " ₽");
            }
        }

        double total = orderService.calculatePrice(currentOrder);
        System.out.println("\nЗаказ #" + currentOrder.getOrderId() + " оформлен.");
        System.out.println("Итого: " + currentOrder.getTotalPrice() + " ₽");
        allOrders.add(currentOrder);
    }

    private static void applyDiscount(Scanner scanner, OrderService orderService,
                                       DiscountManager discountManager) {
        if (currentOrder == null) {
            System.out.println("Создайте заказ перед применением промокода!");
            return;
        }

        System.out.println("\nДоступные промокоды: 24IVT2 (15%), MIN500 (20% при заказе от 500₽), PIZZA3 (25% при 3+ пиццах)");
        System.out.print("Введите промокод: ");
        String code = scanner.nextLine();

        boolean applied = orderService.applyDiscount(currentOrder, code);
        if (applied) {
            double discountPct = discountManager.applyPromoCode(code, currentOrder);
            double newPrice = currentOrder.getTotalPrice() * (1 - discountPct / 100);
            System.out.println("Промокод применён! Скидка: " + discountPct + "%");
            System.out.printf("Новая стоимость заказа: %.2f ₽%n", newPrice);
            currentOrder.setTotalPrice(newPrice);
        } else {
            System.out.println("Промокод не найден или условия не выполнены.");
        }
    }

    private static void trackOrderStatus(Scanner scanner) {
        System.out.print("Введите ID заказа: ");
        String orderId = scanner.nextLine();

        for (Order order : allOrders) {
            if (order.getOrderId().equals(orderId)) {
                System.out.println("Статус заказа " + orderId + ": " + order.getStatus());
                System.out.printf("Сумма: %.2f ₽%n", order.getTotalPrice());
                return;
            }
        }
        System.out.println("Заказ с ID " + orderId + " не найден.");
        if (!allOrders.isEmpty()) {
            System.out.println("Ваши заказы:");
            allOrders.forEach(o -> System.out.println("  - " + o.getOrderId() + " (" + o.getStatus() + ")"));
        }
    }


    private static int readInt(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double readDouble(Scanner scanner) {
        try {
            return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода, использую 0.");
            return 0;
        }
    }
}
