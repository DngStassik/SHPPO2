package com.pizzeria.model;

import java.util.*;


public class CustomPizza implements PizzaComponent {
    private String name;
    private double basePrice;
    private List<Ingredient> ingredients;
    private static long nextId = 1;
    private long id;

    public CustomPizza(String name, double basePrice, List<Ingredient> ingredients) {
        this.id = nextId++;
        this.name = name;
        this.basePrice = basePrice;
        this.ingredients = new ArrayList<>(ingredients);
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" (").append(basePrice).append(" ₽)");
        for (Ingredient ing : ingredients) {
            sb.append("\n  + ").append(ing.getName()).append(" (").append(ing.getPrice()).append(" ₽)");
        }
        return sb.toString();
    }

    @Override
    public double getPrice() {
        double total = basePrice;
        for (Ingredient ing : ingredients) {
            total += ing.getPrice();
        }
        return total;
    }

    public void addIngredient(Ingredient ingredient) {
        this.ingredients.add(ingredient);
    }

    public void removeIngredient(String ingredientName) {
        this.ingredients.removeIf(ing -> ing.getName().equalsIgnoreCase(ingredientName));
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public long getId() {
        return id;
    }
}
