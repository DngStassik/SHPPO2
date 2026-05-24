package com.pizzeria.components;

import java.util.ArrayList;
import java.util.List;

public class IngredientManager {
    private List<PizzaIngredient> availableIngredients;
    private DataPersistence persistence;

    public IngredientManager() {
        this.availableIngredients = new ArrayList<>();
        this.persistence = new DataPersistence();
        loadIngredients();
    }

    private void loadIngredients() {
        List<PizzaIngredient> loaded = persistence.loadIngredients();
        if (loaded.isEmpty()) {
            initializeDefaultIngredients();
        } else {
            availableIngredients.addAll(loaded);
        }
    }

    private void initializeDefaultIngredients() {
        availableIngredients.add(new PizzaIngredient("Сыр моцарелла", 100.0, 280));
        availableIngredients.add(new PizzaIngredient("Помидоры", 50.0, 18));
        availableIngredients.add(new PizzaIngredient("Пепперони", 150.0, 480));
        availableIngredients.add(new PizzaIngredient("Грибы", 80.0, 22));
        availableIngredients.add(new PizzaIngredient("Перец", 60.0, 31));
        availableIngredients.add(new PizzaIngredient("Лук", 40.0, 40));
        saveIngredients();
    }

    public List<PizzaIngredient> getIngredients() {
        return new ArrayList<>(availableIngredients);
    }

    public PizzaIngredient getIngredientByIndex(int index) {
        if (index >= 0 && index < availableIngredients.size()) {
            return availableIngredients.get(index);
        }
        return null;
    }

    public void addIngredient(PizzaIngredient ingredient) {
        availableIngredients.add(ingredient);
        saveIngredients();
    }

    public int getIngredientCount() {
        return availableIngredients.size();
    }

    private void saveIngredients() {
        persistence.saveIngredients(availableIngredients);
    }

    public void displayMenu() {
        System.out.println("\n===== ВЫБЕРИТЕ ИНГРЕДИЕНТЫ =====");
        for (int i = 0; i < availableIngredients.size(); i++) {
            PizzaIngredient ing = availableIngredients.get(i);
            System.out.println((i + 1) + ". " + ing);
        }
        System.out.println("0. Готово");
    }

    public void listAll() {
        System.out.println("\n===== ВСЕ ИНГРЕДИЕНТЫ =====");
        for (int i = 0; i < availableIngredients.size(); i++) {
            PizzaIngredient ing = availableIngredients.get(i);
            System.out.println((i + 1) + ". " + ing.getName() + " - " + ing.getPrice() + " ₽ (" + ing.getCalories() + " ккал)");
        }
    }
}
