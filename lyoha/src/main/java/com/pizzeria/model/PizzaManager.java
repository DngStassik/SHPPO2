package com.pizzeria.model;

import java.util.*;


public class PizzaManager {
    private static PizzaManager instance;
    private Map<Integer, PizzaTemplate> predefinedPizzas;
    private List<Ingredient> availableComponents;

    private PizzaManager() {
        this.predefinedPizzas = new LinkedHashMap<>();
        this.availableComponents = new ArrayList<>();
        initializePredefinedPizzas();
        initializeComponents();
    }

    public static PizzaManager getInstance() {
        if (instance == null) {
            instance = new PizzaManager();
        }
        return instance;
    }

    private void initializePredefinedPizzas() {
        
        PizzaTemplate margherita = new PizzaTemplate("Маргарита", 400.0);
        margherita.addComponent(new Ingredient("Моцарелла", 100));
        margherita.addComponent(new Ingredient("Помидоры", 80));
        margherita.addComponent(new Ingredient("Базилик", 50));
        predefinedPizzas.put(1, margherita);

        
        PizzaTemplate pepperoni = new PizzaTemplate("Пепперони", 500.0);
        pepperoni.addComponent(new Ingredient("Моцарелла", 100));
        pepperoni.addComponent(new Ingredient("Пепперони", 150));
        pepperoni.addComponent(new Ingredient("Помидоры", 80));
        predefinedPizzas.put(2, pepperoni);

        
        PizzaTemplate fourCheese = new PizzaTemplate("Четыре сыра", 550.0);
        fourCheese.addComponent(new Ingredient("Моцарелла", 100));
        fourCheese.addComponent(new Ingredient("Горгонзола", 120));
        fourCheese.addComponent(new Ingredient("Пармезан", 110));
        fourCheese.addComponent(new Ingredient("Фета", 100));
        predefinedPizzas.put(3, fourCheese);

        
        PizzaTemplate vegetarian = new PizzaTemplate("Овощная", 380.0);
        vegetarian.addComponent(new Ingredient("Моцарелла", 100));
        vegetarian.addComponent(new Ingredient("Помидоры", 80));
        vegetarian.addComponent(new Ingredient("Перец", 70));
        vegetarian.addComponent(new Ingredient("Грибы", 90));
        vegetarian.addComponent(new Ingredient("Лук", 50));
        predefinedPizzas.put(4, vegetarian);
    }

    private void initializeComponents() {
        availableComponents.add(new Ingredient("Моцарелла", 100));
        availableComponents.add(new Ingredient("Пармезан", 110));
        availableComponents.add(new Ingredient("Горгонзола", 120));
        availableComponents.add(new Ingredient("Фета", 100));
        availableComponents.add(new Ingredient("Помидоры", 80));
        availableComponents.add(new Ingredient("Перец", 70));
        availableComponents.add(new Ingredient("Грибы", 90));
        availableComponents.add(new Ingredient("Лук", 50));
        availableComponents.add(new Ingredient("Оливки", 85));
        availableComponents.add(new Ingredient("Пепперони", 150));
        availableComponents.add(new Ingredient("Ветчина", 120));
        availableComponents.add(new Ingredient("Курица", 130));
        availableComponents.add(new Ingredient("Ананас", 100));
        availableComponents.add(new Ingredient("Базилик", 50));
    }

    public Map<Integer, PizzaTemplate> getPredefinedPizzas() {
        return predefinedPizzas;
    }

    public List<Ingredient> getAvailableComponents() {
        return availableComponents;
    }

    public void addPredefinedPizza(String name, double basePrice, List<Ingredient> components) {
        int newId = predefinedPizzas.size() + 1;
        PizzaTemplate template = new PizzaTemplate(name, basePrice);
        for (Ingredient component : components) {
            template.addComponent(component);
        }
        predefinedPizzas.put(newId, template);
        System.out.println("Новая пицца '" + name + "' добавлена с ID: " + newId);
    }

    public void addComponent(String name, double price, String description) {
        Ingredient component = new Ingredient(name, price);
        availableComponents.add(component);
        System.out.println("Новый компонент '" + name + "' добавлен (цена: " + price + " ₽)");
    }

    public void updateComponentPrice(String componentName, double newPrice) {
        for (Ingredient component : availableComponents) {
            if (component.getName().equalsIgnoreCase(componentName)) {
                double oldPrice = component.getPrice();
                component.setPrice(newPrice);
                System.out.println("Цена компонента '" + componentName + "' изменена с " + oldPrice + " ₽ на " + newPrice + " ₽");
                return;
            }
        }
        System.out.println("Компонент '" + componentName + "' не найден");
    }

    
    public CustomPizza createFromPredefined(int pizzaId) {
        if (predefinedPizzas.containsKey(pizzaId)) {
            PizzaTemplate template = predefinedPizzas.get(pizzaId);
            return new CustomPizza(template.getName(), template.getBasePrice(), new ArrayList<>(template.getComponents()));
        }
        return null;
    }

    
    public CustomPizza createCustom() {
        return new CustomPizza("Моя пицца", 200.0, new ArrayList<>());
    }

    
    public static class PizzaTemplate {
        private String name;
        private double basePrice;
        private List<Ingredient> components;

        public PizzaTemplate(String name, double basePrice) {
            this.name = name;
            this.basePrice = basePrice;
            this.components = new ArrayList<>();
        }

        public void addComponent(Ingredient component) {
            this.components.add(component);
        }

        public String getName() {
            return name;
        }

        public double getBasePrice() {
            return basePrice;
        }

        public List<Ingredient> getComponents() {
            return components;
        }

        public double getTotalPrice() {
            double total = basePrice;
            for (Ingredient component : components) {
                total += component.getPrice();
            }
            return total;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(name).append(" (").append(basePrice).append(" ₽)\n");
            for (Ingredient component : components) {
                sb.append("  + ").append(component.getName()).append(" (").append(component.getPrice()).append(" ₽)\n");
            }
            sb.append("  ИТОГО: ").append(getTotalPrice()).append(" ₽");
            return sb.toString();
        }
    }
}
