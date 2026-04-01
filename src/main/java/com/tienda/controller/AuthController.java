package com.tienda.controller;

import com.tienda.model.User;
import com.tienda.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    // 🔹 Mostrar formulario de registro
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    // 🔹 Procesar registro
    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {

        System.out.println("🔥 ENTRÓ AL REGISTER");

        User savedUser = userService.register(user);

        System.out.println("✅ USUARIO GUARDADO: " + savedUser.getEmail());

        return "redirect:/login";
    }

    // 🔹 Mostrar login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // 🔹 Página principal después del login
    @GetMapping("/")
    public String home() {
        return "index"; // necesitas crear index.html
    }
}