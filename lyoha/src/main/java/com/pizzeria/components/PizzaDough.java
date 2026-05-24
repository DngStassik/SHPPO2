package com.pizzeria.components;


public class PizzaDough {
    private String name;
    private double price;
    private double calories;

    public PizzaDough(String name, double price, double calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getCalories() {
        return calories;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    @Override
    public String toString() {
        return name + " (+" + price + " ₽ | " + calories + " ккал)";
    }
}
