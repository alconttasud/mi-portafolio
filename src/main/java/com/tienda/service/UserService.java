package com.tienda.service;

import com.tienda.model.User;
import com.tienda.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder encoder;

    // 🔹 Registrar usuario
    public User register(User user) {

        // 🔍 Validar si el email ya existe
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        // 🔐 Encriptar contraseña
        user.setPassword(encoder.encode(user.getPassword()));

        // 👤 Asignar rol por defecto
        user.setRole("CLIENT");

        // 💾 Guardar en base de datos
        User savedUser = userRepository.save(user);

        // 🧪 Log para verificar
        System.out.println("✅ USUARIO GUARDADO: " + savedUser.getEmail());

        return savedUser;
    }

    // 🔹 (Opcional) buscar por email
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
}