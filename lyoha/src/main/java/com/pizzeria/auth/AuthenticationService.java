package com.pizzeria.auth;

import java.util.*;

public class AuthenticationService {
    private Map<String, User> users;
    private User currentUser;

    public AuthenticationService() {
        this.users = new HashMap<>();
        initializeDefaultUsers();
    }

    private void initializeDefaultUsers() {
        
        users.put("admin", new User("admin", "admin123", UserRole.ADMIN));
        users.put("manager", new User("manager", "manager123", UserRole.ADMIN));

        
        users.put("user1", new User("user1", "user123", UserRole.CUSTOMER));
        users.put("user2", new User("user2", "user123", UserRole.CUSTOMER));
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.validatePassword(password)) {
            this.currentUser = user;
            System.out.println("Добро пожаловать, " + user.getUsername() + " (" + user.getRole().getDescription() + ")!");
            return user;
        }
        return null;
    }

    public void logout() {
        if (currentUser != null) {
            System.out.println("До свидания, " + currentUser.getUsername() + "!");
            currentUser = null;
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isAdminLoggedIn() {
        return currentUser != null && currentUser.getRole() == UserRole.ADMIN;
    }

    public boolean isCustomerLoggedIn() {
        return currentUser != null && currentUser.getRole() == UserRole.CUSTOMER;
    }

    public void registerUser(String username, String password, UserRole role) {
        if (!users.containsKey(username)) {
            users.put(username, new User(username, password, role));
            System.out.println("Пользователь " + username + " успешно зарегистрирован!");
        } else {
            System.out.println("Пользователь с таким именем уже существует!");
        }
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
}
