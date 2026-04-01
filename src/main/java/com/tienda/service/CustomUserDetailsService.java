package com.tienda.service;

import com.tienda.model.User;
import com.tienda.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        // 🔍 Log para verificar login
        System.out.println("🔍 BUSCANDO USUARIO: " + email);

        // 🔎 Buscar usuario en la base de datos
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        // 📦 Log para confirmar que existe
        System.out.println("📦 USUARIO EN BD: " + user.getEmail());
        System.out.println("🔐 PASSWORD EN BD (encriptada): " + user.getPassword());

        // 🔐 Retornar usuario para Spring Security
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole()) // 👈 CLIENT o ADMIN (sin ROLE_)
                .build();
    }
}




