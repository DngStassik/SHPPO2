package com.pizzeria.config;

import com.pizzeria.auth.*;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final AuthenticationService authenticationService;
    
    public UserService(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
        System.out.println("[DI] UserService инициализирован");
    }
    
    public User authenticate(String username, String password) {
        System.out.println("[SERVICE] Попытка аутентификации пользователя: " + username);
        User user = authenticationService.login(username, password);
        if (user != null) {
            System.out.println("[SERVICE] Пользователь успешно аутентифицирован: " + username + " (" + user.getRole().getDescription() + ")");
        } else {
            System.out.println("[SERVICE] Ошибка аутентификации для пользователя: " + username);
        }
        return user;
    }
    
    public AuthenticationService getAuthenticationService() {
        return authenticationService;
    }
}
