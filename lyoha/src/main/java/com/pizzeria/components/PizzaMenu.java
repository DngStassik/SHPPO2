package com.pizzeria.components;

import com.pizzeria.model.BasePizza;
import java.util.ArrayList;
import java.util.List;

public class PizzaMenu {
    private List<BasePizza> predefinedPizzas;
    private DataPersistence persistence;

    public PizzaMenu() {
        this.predefinedPizzas = new ArrayList<>();
        this.persistence = new DataPersistence();
        loadPizzas();
    }

    private void loadPizzas() {
        List<BasePizza> loaded = persistence.loadPizzas();
        if (loaded.isEmpty()) {
            initializeDefaultPizzas();
        } else {
            predefinedPizzas.addAll(loaded);
        }
    }

    private void initializeDefaultPizzas() {
        predefinedPizzas.add(new BasePizza("Маргарита", 350.0));
        predefinedPizzas.add(new BasePizza("Пепперони", 400.0));
        predefinedPizzas.add(new BasePizza("Четыре сыра", 450.0));
        predefinedPizzas.add(new BasePizza("Овощная", 380.0));
        savePizzas();
    }

    public List<BasePizza> getPizzas() {
        return new ArrayList<>(predefinedPizzas);
    }

    public BasePizza getPizzaByIndex(int index) {
        if (index >= 0 && index < predefinedPizzas.size()) {
            return predefinedPizzas.get(index);
        }
        return null;
    }

    public void addPizza(BasePizza pizza) {
        predefinedPizzas.add(pizza);
        savePizzas();
    }

    public int getPizzaCount() {
        return predefinedPizzas.size();
    }

    private void savePizzas() {
        persistence.savePizzas(predefinedPizzas);
    }

    public void displayMenu() {
        System.out.println("\n===== МЕНЮ ПИЦЦ =====");
        for (int i = 0; i < predefinedPizzas.size(); i++) {
            BasePizza pizza = predefinedPizzas.get(i);
            System.out.println((i + 1) + ". " + pizza.getDescription() + " - " + pizza.getPrice() + " ₽");
        }
        System.out.println((predefinedPizzas.size() + 1) + ". Собрать свою пиццу");
        System.out.println((predefinedPizzas.size() + 2) + ". Вернуться назад");
    }
}
