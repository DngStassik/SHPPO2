package com.pizzeria.product;

public class Drink implements Product {
    private String name;
    private double price;
    private String volume; 
    private String description;

    public Drink(String name, double price, String volume) {
        this.name = name;
        this.price = price;
        this.volume = volume;
        this.description = volume + " мл";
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
        return "Напиток";
    }

    public String getVolume() {
        return volume;
    }

    @Override
    public String toString() {
        return "☕ " + name + " (" + volume + " мл) - " + price + "₽";
    }
}
