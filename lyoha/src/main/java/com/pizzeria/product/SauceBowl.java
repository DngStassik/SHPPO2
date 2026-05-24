package com.pizzeria.product;

public class SauceBowl implements Product {
    private String name;
    private double price;
    private String volume; 
    private String description;

    public SauceBowl(String name, double price, String volume) {
        this.name = name;
        this.price = price;
        this.volume = volume;
        this.description = volume + " мл соуса";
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
        return "Соус";
    }

    public String getVolume() {
        return volume;
    }

    @Override
    public String toString() {
        return "🥣 " + name + " (" + volume + " мл) - " + price + "₽";
    }
}
