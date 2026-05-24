package com.pizzeria;

import com.pizzeria.auth.*;
import com.pizzeria.model.*;
import com.pizzeria.pricing.*;
import com.pizzeria.components.*;
import com.pizzeria.discount.*;
import java.util.*;

public class Main {
    private static List<Order> allOrders = new ArrayList<>();
    private static Order currentOrder = null;
    private static Scanner scanner = new Scanner(System.in);
    private static AuthenticationService authService = new AuthenticationService();
    private static User currentUser = null;
    
    private static PricingStrategy pricingStrategy = new SimplePricingStrategy();
    
    private static PizzaMenu pizzaMenu = new PizzaMenu();
    private static IngredientManager ingredientManager = new IngredientManager();
    private static BeverageManager beverageManager = new BeverageManager();
    private static DiscountManager discountManager = new DiscountManager();
    private static DoughManager doughManager = new DoughManager();
    private static SauceManager sauceManager = new SauceManager();

    public static void main(String[] args) {
        System.out.println("===== Система управления пиццерией =====");
        boolean running = true;
        while (running) {
            boolean authenticated = false;
            while (!authenticated) {
                displayAuthenticationMenu();
                int choice = getIntInput("Выберите: ");
                if (handleAuthenticationMenu(choice)) {
                    authenticated = true;
                }
            }
            boolean inMenu = true;
            while (inMenu) {
                displayMainMenu();
                int choice = getIntInput("Выберите: ");
                inMenu = handleMainMenuChoice(choice);
            }
            authService.logout();
        }
        System.out.println("Спасибо за использование!");
        scanner.close();
    }

    private static void displayAuthenticationMenu() {
        System.out.println("\n===== ВХОД =====");
        System.out.println("1. Администратор");
        System.out.println("2. Пользователь");
        System.out.println("3. Выход");
    }

    private static boolean handleAuthenticationMenu(int choice) {
        switch (choice) {
            case 1:
                loginAsAdmin();
                return currentUser != null && currentUser.getRole() == UserRole.ADMIN;
            case 2:
                loginAsCustomer();
                return currentUser != null && currentUser.getRole() == UserRole.CUSTOMER;
            case 3:
                System.exit(0);
                return false;
            default:
                return false;
        }
    }

    private static void loginAsAdmin() {
        System.out.println("\n===== АДМИНИСТРАТОР =====");
        System.out.print("Имя: ");
        String username = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();
        User user = authService.login(username, password);
        if (user != null && user.getRole() == UserRole.ADMIN) {
            currentUser = user;
        }
    }

    private static void loginAsCustomer() {
        System.out.println("\n===== ПОЛЬЗОВАТЕЛЬ =====");
        System.out.print("Ваше имя: ");
        String username = scanner.nextLine();
        
        User user = new User(username, "", UserRole.CUSTOMER);
        currentUser = user;
        System.out.println("Добро пожаловать, " + username + "!");
    }

    private static void displayMainMenu() {
        System.out.println("\n===== МЕНЮ (" + currentUser.getRole().getDescription() + ") =====");
        if (authService.isAdminLoggedIn()) {
            System.out.println("1. Редактирование цены");
            System.out.println("2. Добавление компонентов");
            System.out.println("3. Выход из программы");
        } else {
            System.out.println("1. Создать заказ");
            System.out.println("2. Скидка");
            System.out.println("3. Статус");
            System.out.println("4. Выход");
        }
    }

    private static boolean handleMainMenuChoice(int choice) {
        if (authService.isAdminLoggedIn()) {
            switch (choice) {
                case 1:
                    editPrices();
                    return true;
                case 2:
                    manageComponentsMenu();
                    return true;
                case 3:
                    return false;
                default:
                    return true;
            }
        } else {
            switch (choice) {
                case 1:
                    createOrder();
                    return true;
                case 2:
                    applyDiscount();
                    return true;
                case 3:
                    trackOrderStatus();
                    return true;
                case 4:
                    return false;
                default:
                    return true;
            }
        }
    }

    private static void createOrder() {
        System.out.print("Адрес: ");
        String address = scanner.nextLine();
        currentOrder = new Order(UUID.randomUUID().toString(), "Клиент", address);
        
        boolean adding = true;
        while (adding) {
            System.out.println("\n1-Выбрать пиццу 2-Собрать свою 3-Выбрать напиток 4-Готово");
            int choice = getIntInput("Выбор: ");
            
            if (choice == 1) {
                selectPizzaFromMenu();
            } else if (choice == 2) {
                buildCustomPizza();
            } else if (choice == 3) {
                selectBeverage();
            } else if (choice == 4) {
                adding = false;
            } else {
                System.out.println("Неверный выбор (1-4)");
            }
        }
        
        if (!currentOrder.getPizzas().isEmpty()) {
            allOrders.add(currentOrder);
            double price = pricingStrategy.calculatePrice(currentOrder.getPizzas());
            System.out.println("Заказ создан!");
            System.out.println("ID: " + currentOrder.getOrderId());
            System.out.println("Сумма: " + price + " ₽");
            
            if (currentOrder.getPizzas().size() >= 2) {
                System.out.println("Скидка 15% применена на вторую пиццу!");
            }
        } else {
            System.out.println("Заказ пуст!");
        }
    }

    private static void selectPizzaFromMenu() {
        pizzaMenu.displayMenu();
        int choice = getIntInput("Выбор: ");
        
        if (choice >= 1 && choice <= pizzaMenu.getPizzaCount()) {
            BasePizza pizza = pizzaMenu.getPizzaByIndex(choice - 1);
            if (pizza != null) {
                currentOrder.addPizza(pizza);
                System.out.println(pizza.getDescription() + " добавлено");
                
                if (currentOrder.getPizzas().size() == 2) {
                    System.out.println("Ко второй пицце применена скидка 15%!");
                }
            }
        } else if (choice == pizzaMenu.getPizzaCount() + 1) {
            System.out.println("Вернулись в меню");
        } else {
            System.out.println("Неверный выбор");
        }
    }

    private static void buildCustomPizza() {
        System.out.print("Название пиццы: ");
        String pizzaName = scanner.nextLine();
        com.pizzeria.components.CustomPizza customPizza = new com.pizzeria.components.CustomPizza(pizzaName, 200.0);
        
        System.out.println("\n===== ВЫБЕРИТЕ ТЕСТО =====");
        doughManager.displayMenu();
        int doughChoice = getIntInput("Выбор теста: ");
        
        if (doughChoice >= 1 && doughChoice <= doughManager.getDoughCount()) {
            PizzaDough selectedDough = doughManager.getDoughByIndex(doughChoice - 1);
            if (selectedDough != null) {
                customPizza.setDough(selectedDough);
                System.out.println("Тесто: " + selectedDough.getName() + " +" + selectedDough.getPrice() + "₽");
            }
        } else {
            System.out.println("Неверный выбор теста");
            return;
        }
        
        System.out.println("\n===== ВЫБЕРИТЕ СОУС =====");
        sauceManager.displayMenu();
        int sauceChoice = getIntInput("Выбор соуса: ");
        
        if (sauceChoice >= 1 && sauceChoice <= sauceManager.getSauceCount()) {
            PizzaSauce selectedSauce = sauceManager.getSauceByIndex(sauceChoice - 1);
            if (selectedSauce != null) {
                customPizza.setSauce(selectedSauce);
                System.out.println("Соус: " + selectedSauce.getName() + " +" + selectedSauce.getPrice() + "₽");
            }
        } else {
            System.out.println("Неверный выбор соуса");
            return;
        }
        
        ingredientManager.displayMenu();
        boolean selectingIngredients = true;
        while (selectingIngredients) {
            int choice = getIntInput("Выбор (0 - готово): ");
            
            if (choice >= 1 && choice <= ingredientManager.getIngredientCount()) {
                PizzaIngredient ingredient = ingredientManager.getIngredientByIndex(choice - 1);
                if (ingredient != null) {
                    customPizza.addIngredient(ingredient);
                    System.out.println(ingredient.getName() + " добавлено");
                }
            } else if (choice == 0) {
                selectingIngredients = false;
            } else {
                System.out.println("Неверный выбор");
            }
        }
        
        if (customPizza.getIngredientCount() > 0) {
            currentOrder.addPizza(customPizza);
            System.out.println("\nПицца '" + pizzaName + "' добавлена!");
            System.out.println("  Тесто: " + customPizza.getDough().getName());
            System.out.println("  Соус: " + customPizza.getSauce().getName());
            System.out.println("  Ингредиентов: " + customPizza.getIngredientCount());
            System.out.println("  Цена: " + customPizza.getPrice() + " ₽");
            
            if (currentOrder.getPizzas().size() == 2) {
                System.out.println("Ко второй пицце применена скидка 15%!");
            }
        } else {
            System.out.println("Пицца без ингредиентов - отменяем");
        }
    }

    private static void applyDiscount() {
        if (currentOrder == null) return;
        
        System.out.println("\n===== ПРИМЕНИТЬ СКИДКУ =====");
        System.out.println("1. Промокод");
        System.out.println("2. Скидка постоянного клиента");
        System.out.println("3. Просмотр доступных промокодов");
        System.out.println("4. Вернуться");
        
        int choice = getIntInput("Выбор: ");
        
        double price = pricingStrategy.calculatePrice(currentOrder.getPizzas());
        
        if (choice == 1) {
            System.out.print("Введите промокод: ");
            String code = scanner.nextLine();
            double discountPercent = discountManager.applyPromoCode(code, currentOrder);
            if (discountPercent > 0) {
                double discount = price * discountPercent / 100;
                System.out.println("Промокод применен!");
                System.out.println("Было: " + price + " Скидка: " + discount + " (" + discountPercent + "%)");
                System.out.println("К оплате: " + (price - discount));
            } else {
                System.out.println("Промокод не найден или не подходит для этого заказа");
            }
        } else if (choice == 2) {
            double discountPercent = discountManager.applyRegularCustomerDiscount(currentUser.getUsername());
            if (discountPercent > 0) {
                double discount = price * discountPercent / 100;
                System.out.println("Скидка постоянного клиента применена!");
                System.out.println("Было: " + price + " Скидка: " + discount + " (" + discountPercent + "%)");
                System.out.println("К оплате: " + (price - discount));
            } else {
                System.out.println("Вы не являетесь постоянным клиентом");
            }
        } else if (choice == 3) {
            System.out.println("\n===== ДОСТУПНЫЕ ПРОМОКОДЫ =====");
            for (com.pizzeria.discount.PromoCode promo : discountManager.getAllPromoCodes()) {
                System.out.println("• " + promo.toString());
            }
        }
    }

    private static void trackOrderStatus() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        for (Order o : allOrders) {
            if (o.getOrderId().equals(id)) {
                o.setStatus(OrderStatus.COOKING);
                
                System.out.println("Готовится...");
                try {
                    Thread.sleep(30000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                o.setStatus(OrderStatus.READY);
                System.out.println("Готов!");
                try {
                    Thread.sleep(30000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                
                o.setStatus(OrderStatus.DELIVERED);
                System.out.println("Доставлен!");
                System.out.println("Статус: " + o.getStatus().getDescription());
                return;
            }
        }
        System.out.println("Не найден");
    }

    private static void displayAllOrders() {
        if (allOrders.isEmpty()) {
            System.out.println("Пусто");
            return;
        }
        for (Order o : allOrders) {
            double price = pricingStrategy.calculatePrice(o.getPizzas());
            System.out.println("- " + o.getOrderId() + " " + o.getStatus().getDescription() + " " + price);
        }
    }

    private static void updateOrderStatus() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        Order found = null;
        for (Order o : allOrders) {
            if (o.getOrderId().equals(id)) {
                found = o;
                break;
            }
        }
        if (found == null) return;
        System.out.println("1-Принят 2-Готовится 3-Готов 4-Доставка 5-Доставлен");
        int s = getIntInput(":");
        switch (s) {
            case 1:
                found.setStatus(OrderStatus.RECEIVED);
                break;
            case 2:
                found.setStatus(OrderStatus.COOKING);
                break;
            case 3:
                found.setStatus(OrderStatus.READY);
                break;
            case 4:
                found.setStatus(OrderStatus.DELIVERY);
                break;
            case 5:
                found.setStatus(OrderStatus.DELIVERED);
                break;
        }
    }

    private static void displayStatistics() {
        System.out.println("Заказов: " + allOrders.size());
        double total = 0;
        for (Order o : allOrders) {
            total += pricingStrategy.calculatePrice(o.getPizzas());
        }
        System.out.println("Выручка: " + total);
    }

    private static void changePricingStrategy() {
        System.out.println("Выберите стратегию ценообразования:");
        System.out.println("1. Простая (Simple)");
        System.out.println("2. Оптовая скидка (Bulk -10% при 3+)");
        System.out.println("3. По времени (Time-based)");
        int s = getIntInput(":");
        switch (s) {
            case 1:
                pricingStrategy = new SimplePricingStrategy();
                break;
            case 2:
                pricingStrategy = new BulkDiscountPricingStrategy(3, 10);
                break;
            case 3:
                pricingStrategy = new TimeBasedPricingStrategy(11, 14, 1.25);
                break;
            default:
                System.out.println("Неизвестная стратегия");
                return;
        }
        System.out.println("Стратегия изменена: " + pricingStrategy.getStrategyName());
    }

    private static void manageUsers() {
        System.out.println("1-Просмотр 2-Добавить");
        int c = getIntInput(":");
        if (c == 1) {
            for (User u : authService.getAllUsers()) {
                System.out.println("- " + u.getUsername());
            }
        } else if (c == 2) {
            System.out.print("Имя: ");
            String n = scanner.nextLine();
            System.out.print("Пароль: ");
            String p = scanner.nextLine();
            System.out.println("1-Админ 2-Пользователь");
            int r = getIntInput(":");
            authService.registerUser(n, p, r == 1 ? UserRole.ADMIN : UserRole.CUSTOMER);
        }
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine());
        } catch (Exception e) {
            return 0;
        }
    }

    private static void manageComponentsMenu() {
        boolean managing = true;
        while (managing) {
            System.out.println("\n===== УПРАВЛЕНИЕ КОМПОНЕНТАМИ =====");
            System.out.println("1. Добавить ингредиент");
            System.out.println("2. Список ингредиентов");
            System.out.println("3. Добавить пиццу");
            System.out.println("4. Список пиццы");
            System.out.println("5. Добавить напиток");
            System.out.println("6. Список напитков");
            System.out.println("7. Управление промокодами");
            System.out.println("8. Вернуться в меню");
            
            int choice = getIntInput("Выбор: ");
            
            switch (choice) {
                case 1:
                    addNewIngredient();
                    break;
                case 2:
                    ingredientManager.listAll();
                    break;
                case 3:
                    addNewPizza();
                    break;
                case 4:
                    listAllPizzas();
                    break;
                case 5:
                    addNewBeverage();
                    break;
                case 6:
                    beverageManager.listAll();
                    break;
                case 7:
                    managePromoCodes();
                    break;
                case 8:
                    managing = false;
                    break;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    private static void addNewIngredient() {
        System.out.print("Название ингредиента: ");
        String name = scanner.nextLine();
        System.out.print("Цена: ");
        double price = getDoubleInput("");
        System.out.print("Калорийность (ккал): ");
        double calories = getDoubleInput("");
        
        PizzaIngredient ingredient = new PizzaIngredient(name, price, calories);
        ingredientManager.addIngredient(ingredient);
        System.out.println("Ингредиент добавлен!");
    }

    private static void addNewPizza() {
        System.out.print("Название пиццы: ");
        String name = scanner.nextLine();
        System.out.print("Цена: ");
        double price = getDoubleInput("");
        
        BasePizza pizza = new BasePizza(name, price);
        pizzaMenu.addPizza(pizza);
        System.out.println("Пицца добавлена!");
    }

    private static void listAllPizzas() {
        System.out.println("\n===== ВСЕ ПИЦЦЫ В МЕНЮ =====");
        java.util.List<BasePizza> pizzas = pizzaMenu.getPizzas();
        if (pizzas.isEmpty()) {
            System.out.println("Меню пусто!");
            return;
        }
        for (int i = 0; i < pizzas.size(); i++) {
            BasePizza pizza = pizzas.get(i);
            System.out.println((i + 1) + ". " + pizza.getDescription() + " - " + pizza.getPrice() + " руб");
        }
    }

    private static void selectBeverage() {
        beverageManager.displayMenu();
        int choice = getIntInput("Выбор: ");
        
        if (choice >= 1 && choice <= beverageManager.getBeverageCount()) {
            Beverage beverage = beverageManager.getBeverageByIndex(choice - 1);
            if (beverage != null) {
                System.out.println(beverage.getName() + " (" + beverage.getPrice() + "₽) добавлено");
            }
        } else if (choice == 0) {
            System.out.println("Напиток не выбран");
        } else {
            System.out.println("Неверный выбор");
        }
    }

    private static void editPrices() {
        boolean editing = true;
        while (editing) {
            System.out.println("\n===== РЕДАКТИРОВАНИЕ ЦЕНЫ =====");
            System.out.println("1. Изменить цену ингредиента");
            System.out.println("2. Изменить цену напитка");
            System.out.println("3. Вернуться в меню");
            
            int choice = getIntInput("Выбор: ");
            
            switch (choice) {
                case 1:
                    editIngredientPrice();
                    break;
                case 2:
                    editBeveragePrice();
                    break;
                case 3:
                    editing = false;
                    break;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    private static void editIngredientPrice() {
        ingredientManager.listAll();
        System.out.print("Выберите ингредиент (номер): ");
        int index = getIntInput("");
        
        if (index >= 1 && index <= ingredientManager.getIngredientCount()) {
            PizzaIngredient ingredient = ingredientManager.getIngredientByIndex(index - 1);
            if (ingredient != null) {
                System.out.print("Новая цена: ");
                double newPrice = getDoubleInput("");
                ingredient.setPrice(newPrice);
                System.out.println("Цена изменена! " + ingredient.getName() + " теперь стоит " + newPrice + "₽");
            }
        } else {
            System.out.println("Неверный выбор");
        }
    }

    private static void editBeveragePrice() {
        beverageManager.listAll();
        System.out.print("Выберите напиток (номер): ");
        int index = getIntInput("");
        
        if (index >= 1 && index <= beverageManager.getBeverageCount()) {
            Beverage beverage = beverageManager.getBeverageByIndex(index - 1);
            if (beverage != null) {
                System.out.print("Новая цена: ");
                double newPrice = getDoubleInput("");
                beverage.setPrice(newPrice);
                System.out.println("Цена изменена! " + beverage.getName() + " теперь стоит " + newPrice + "₽");
            }
        } else {
            System.out.println("Неверный выбор");
        }
    }

    private static void addNewBeverage() {
        System.out.print("Название напитка: ");
        String name = scanner.nextLine();
        System.out.print("Цена: ");
        double price = getDoubleInput("");
        System.out.print("Описание: ");
        String description = scanner.nextLine();
        
        Beverage beverage = new Beverage(name, (int)price, description);
        beverageManager.addBeverage(beverage);
        System.out.println("Напиток добавлен!");
    }

    private static void managePromoCodes() {
        boolean managing = true;
        while (managing) {
            System.out.println("\n===== УПРАВЛЕНИЕ ПРОМОКОДАМИ =====");
            System.out.println("1. Просмотр всех промокодов");
            System.out.println("2. Добавить промокод без условий");
            System.out.println("3. Добавить промокод с минимальной суммой");
            System.out.println("4. Добавить промокод с минимальным количеством пицц");
            System.out.println("5. Вернуться");
            
            int choice = getIntInput("Выбор: ");
            
            switch (choice) {
                case 1:
                    System.out.println("\n===== ВСЕ ПРОМОКОДЫ =====");
                    for (com.pizzeria.discount.PromoCode promo : discountManager.getAllPromoCodes()) {
                        System.out.println("• " + promo.toString());
                    }
                    break;
                case 2:
                    addPromoCodeNoCondition();
                    break;
                case 3:
                    addPromoCodeMinPrice();
                    break;
                case 4:
                    addPromoCodeMinPizzaCount();
                    break;
                case 5:
                    managing = false;
                    break;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    private static void addPromoCodeNoCondition() {
        System.out.print("Код промокода: ");
        String code = scanner.nextLine();
        System.out.print("Скидка (в %): ");
        double discount = getDoubleInput("");
        
        discountManager.addPromoCode(code, discount);
        System.out.println("Промокод '" + code + "' добавлен!");
    }

    private static void addPromoCodeMinPrice() {
        System.out.print("Код промокода: ");
        String code = scanner.nextLine();
        System.out.print("Скидка (в %): ");
        double discount = getDoubleInput("");
        System.out.print("Минимальная сумма заказа: ");
        double minPrice = getDoubleInput("");
        
        discountManager.addPromoCode(code, discount, new com.pizzeria.discount.MinPriceCondition(minPrice));
        System.out.println("Промокод '" + code + "' добавлен с условием минимальной суммы " + minPrice + " руб!");
    }

    private static void addPromoCodeMinPizzaCount() {
        System.out.print("Код промокода: ");
        String code = scanner.nextLine();
        System.out.print("Скидка (в %): ");
        double discount = getDoubleInput("");
        System.out.print("Минимальное количество пицц: ");
        int minCount = getIntInput("");
        
        discountManager.addPromoCode(code, discount, new com.pizzeria.discount.MinPizzaCountCondition(minCount));
        System.out.println("Промокод '" + code + "' добавлен с условием минимум " + minCount + " пицц!");
    }
}

