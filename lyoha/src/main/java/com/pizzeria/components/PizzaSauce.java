package com.pizzeria.components;


public class PizzaSauce {
    private String name;
    private double price;

    public PizzaSauce(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " +" + price + "₽";
    }
}
