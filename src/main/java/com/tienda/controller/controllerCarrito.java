package com.tienda.controller;

import com.tienda.Carrito;
import com.tienda.Producto;
import com.tienda.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    @Autowired
    private Carrito carrito;

    @Autowired
    private ProductoRepository repo;

    @GetMapping
    public String ver(Model model) {
        model.addAttribute("carrito", carrito.getProductos());
        model.addAttribute("total", carrito.total());
        return "carrito";
    }

    @GetMapping("/agregar/{id}")
    public String agregar(@PathVariable Long id) {
        Producto p = repo.findById(id).orElse(null);
        carrito.agregar(p);
        return "redirect:/productos";
    }
}