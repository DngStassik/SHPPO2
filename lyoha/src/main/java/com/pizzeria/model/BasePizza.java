package com.pizzeria.model;


public class BasePizza implements PizzaComponent {
    private String name;
    private double basePrice;

    public BasePizza(String name, double basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public double getPrice() {
        return basePrice;
    }
}
