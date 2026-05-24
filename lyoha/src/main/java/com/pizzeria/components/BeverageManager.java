package com.pizzeria.components;

import java.util.*;

public class BeverageManager {
    private List<Beverage> availableBeverages;
    private DataPersistence persistence;

    public BeverageManager() {
        this.availableBeverages = new ArrayList<>();
        this.persistence = new DataPersistence();
        loadBeverages();
    }

    private void loadBeverages() {
        List<Beverage> loaded = persistence.loadBeverages();
        if (loaded.isEmpty()) {
            initializeDefaultBeverages();
        } else {
            availableBeverages.addAll(loaded);
        }
    }

    private void initializeDefaultBeverages() {
        availableBeverages.add(new Beverage("Кола", 80, "Классическая кола"));
        availableBeverages.add(new Beverage("Спрайт", 80, "Лимонный напиток"));
        availableBeverages.add(new Beverage("Апельсиновый сок", 100, "Свежий апельсиновый сок"));
        availableBeverages.add(new Beverage("Вода", 40, "Минеральная вода"));
        availableBeverages.add(new Beverage("Молочный коктейль", 110, "Молочный коктейль"));
        saveBeverages();
    }

    public List<Beverage> getBeverages() {
        return availableBeverages;
    }

    public Beverage getBeverageByIndex(int index) {
        if (index >= 0 && index < availableBeverages.size()) {
            return availableBeverages.get(index);
        }
        return null;
    }

    public void addBeverage(Beverage beverage) {
        availableBeverages.add(beverage);
        saveBeverages();
    }

    public int getBeverageCount() {
        return availableBeverages.size();
    }

    private void saveBeverages() {
        persistence.saveBeverages(availableBeverages);
    }

    public void displayMenu() {
        System.out.println("\n===== НАПИТКИ =====");
        for (int i = 0; i < availableBeverages.size(); i++) {
            System.out.println((i + 1) + ". " + availableBeverages.get(i).getName() + 
                             " - " + availableBeverages.get(i).getPrice() + "₽");
        }
        System.out.println("0. Пропустить выбор напитка");
    }

    public void listAll() {
        System.out.println("\n===== ВСЕ НАПИТКИ =====");
        for (int i = 0; i < availableBeverages.size(); i++) {
            System.out.println((i + 1) + ". " + availableBeverages.get(i).toString());
        }
    }
}
