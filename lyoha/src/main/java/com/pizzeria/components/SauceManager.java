package com.pizzeria.components;

import java.util.*;


public class SauceManager {
    private List<PizzaSauce> availableSauces;

    public SauceManager() {
        this.availableSauces = new ArrayList<>();
        initializeDefaultSauces();
    }

    private void initializeDefaultSauces() {
        availableSauces.add(new PizzaSauce("Томатный соус", 20));
        availableSauces.add(new PizzaSauce("Белый соус", 30));
        availableSauces.add(new PizzaSauce("Барбекю соус", 40));
        availableSauces.add(new PizzaSauce("Пикантный соус", 35));
        availableSauces.add(new PizzaSauce("Оливковый соус", 50));
        availableSauces.add(new PizzaSauce("Сливочный соус", 45));
    }

    public List<PizzaSauce> getSauces() {
        return availableSauces;
    }

    public PizzaSauce getSauceByIndex(int index) {
        if (index >= 0 && index < availableSauces.size()) {
            return availableSauces.get(index);
        }
        return null;
    }

    public void addSauce(PizzaSauce sauce) {
        availableSauces.add(sauce);
    }

    public int getSauceCount() {
        return availableSauces.size();
    }

    public void displayMenu() {
        System.out.println("\n===== СОУСЫ =====");
        for (int i = 0; i < availableSauces.size(); i++) {
            System.out.println((i + 1) + ". " + availableSauces.get(i).getName() + 
                             " +" + availableSauces.get(i).getPrice() + "₽");
        }
    }

    public void listAll() {
        System.out.println("\n===== ВСЕ СОУСЫ =====");
        for (int i = 0; i < availableSauces.size(); i++) {
            System.out.println((i + 1) + ". " + availableSauces.get(i).toString());
        }
    }
}
