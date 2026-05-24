package com.pizzeria.components;

import java.util.*;


public class DoughManager {
    private List<PizzaDough> availableDoughs;

    public DoughManager() {
        this.availableDoughs = new ArrayList<>();
        initializeDefaultDoughs();
    }

    private void initializeDefaultDoughs() {
        availableDoughs.add(new PizzaDough("Тонкое тесто", 30, 200));
        availableDoughs.add(new PizzaDough("Толстое тесто", 50, 350));
        availableDoughs.add(new PizzaDough("С сырными бортиками", 80, 400));
    }

    public List<PizzaDough> getDoughs() {
        return availableDoughs;
    }

    public PizzaDough getDoughByIndex(int index) {
        if (index >= 0 && index < availableDoughs.size()) {
            return availableDoughs.get(index);
        }
        return null;
    }

    public void addDough(PizzaDough dough) {
        availableDoughs.add(dough);
    }

    public int getDoughCount() {
        return availableDoughs.size();
    }

    public void displayMenu() {
        System.out.println("\n===== ВИДЫ ТЕСТА =====");
        for (int i = 0; i < availableDoughs.size(); i++) {
            System.out.println((i + 1) + ". " + availableDoughs.get(i).getName() + 
                             " +" + availableDoughs.get(i).getPrice() + "₽");
        }
    }

    public void listAll() {
        System.out.println("\n===== ВСЕ ВИДЫ ТЕСТА =====");
        for (int i = 0; i < availableDoughs.size(); i++) {
            System.out.println((i + 1) + ". " + availableDoughs.get(i).toString());
        }
    }
}
