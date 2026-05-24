package com.pizzeria.components;

import java.io.*;
import java.util.*;
import com.pizzeria.model.BasePizza;

public class DataPersistence {
    private static final String DATA_DIR = "data";
    private static final String INGREDIENTS_FILE = "data/ingredients.txt";
    private static final String BEVERAGES_FILE = "data/beverages.txt";
    private static final String PIZZAS_FILE = "data/pizzas.txt";

    public DataPersistence() {
        new File(DATA_DIR).mkdirs();
    }

    public void saveIngredients(List<PizzaIngredient> ingredients) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(INGREDIENTS_FILE))) {
            for (PizzaIngredient ingredient : ingredients) {
                writer.println(ingredient.getName() + "|" + ingredient.getPrice() + "|" + ingredient.getCalories());
            }
        } catch (IOException e) {
            System.err.println("Ошибка сохранения ингредиентов: " + e.getMessage());
        }
    }

    public List<PizzaIngredient> loadIngredients() {
        List<PizzaIngredient> ingredients = new ArrayList<>();
        File file = new File(INGREDIENTS_FILE);
        if (!file.exists()) {
            return ingredients;
        }
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    ingredients.add(new PizzaIngredient(parts[0], Double.parseDouble(parts[1]), Double.parseDouble(parts[2])));
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка загрузки ингредиентов: " + e.getMessage());
        }
        return ingredients;
    }

    public void saveBeverages(List<Beverage> beverages) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(BEVERAGES_FILE))) {
            for (Beverage beverage : beverages) {
                writer.println(beverage.getName() + "|" + beverage.getPrice() + "|" + beverage.getDescription());
            }
        } catch (IOException e) {
            System.err.println("Ошибка сохранения напитков: " + e.getMessage());
        }
    }

    public List<Beverage> loadBeverages() {
        List<Beverage> beverages = new ArrayList<>();
        File file = new File(BEVERAGES_FILE);
        if (!file.exists()) {
            return beverages;
        }
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    beverages.add(new Beverage(parts[0], (int)Double.parseDouble(parts[1]), parts[2]));
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка загрузки напитков: " + e.getMessage());
        }
        return beverages;
    }

    public void savePizzas(List<BasePizza> pizzas) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PIZZAS_FILE))) {
            for (BasePizza pizza : pizzas) {
                writer.println(pizza.getDescription() + "|" + pizza.getPrice());
            }
        } catch (IOException e) {
            System.err.println("Ошибка сохранения пицц: " + e.getMessage());
        }
    }

    public List<BasePizza> loadPizzas() {
        List<BasePizza> pizzas = new ArrayList<>();
        File file = new File(PIZZAS_FILE);
        if (!file.exists()) {
            return pizzas;
        }
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length == 2) {
                    pizzas.add(new BasePizza(parts[0], Double.parseDouble(parts[1])));
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка загрузки пицц: " + e.getMessage());
        }
        return pizzas;
    }
}
