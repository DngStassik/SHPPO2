package com.pizzeria.config;

import com.pizzeria.components.*;
import org.springframework.stereotype.Service;

@Service
public class ComponentService {
    private final IngredientManager ingredientManager;
    private final BeverageManager beverageManager;
    private final DoughManager doughManager;
    
    public ComponentService(IngredientManager ingredientManager,
                           BeverageManager beverageManager,
                           DoughManager doughManager) {
        this.ingredientManager = ingredientManager;
        this.beverageManager = beverageManager;
        this.doughManager = doughManager;
        System.out.println("[DI] ComponentService инициализирован");
    }
    
    public void addIngredient(String name, double price, double calories) {
        System.out.println("[SERVICE] Добавление ингредиента: " + name);
        PizzaIngredient ingredient = new PizzaIngredient(name, price, calories);
        ingredientManager.addIngredient(ingredient);
        System.out.println("[SERVICE] Ингредиент добавлен успешно");
    }
    
    public void listAllComponents() {
        System.out.println("[SERVICE] Вывод всех компонентов");
        ingredientManager.listAll();
        beverageManager.listAll();
        doughManager.displayMenu();
    }
    
    public IngredientManager getIngredientManager() {
        return ingredientManager;
    }
    
    public BeverageManager getBeverageManager() {
        return beverageManager;
    }
    
    public DoughManager getDoughManager() {
        return doughManager;
    }
}
