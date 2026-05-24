package com.pizzeria.product;

public class Dessert implements Product {
    private String name;
    private double price;
    private String description;
    private int servings;

    public Dessert(String name, double price, String description, int servings) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.servings = servings;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public String getCategory() {
        return "Десерт";
    }

    public int getServings() {
        return servings;
    }

    @Override
    public String toString() {
        return "🍰 " + name + " (" + servings + " порции) - " + price + "₽";
    }
}
