package com.marketapp.demo.controller;

import com.marketapp.demo.model.Category;
import com.marketapp.demo.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/modules/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // Mostrar lista
    @GetMapping
    public String listarCategorias(Model model) {
        model.addAttribute("listaCategorias", categoryService.listarCategorias());
        model.addAttribute("categoria", new Category());
        return "modules/category :: content";
    }

    // Guardar
    @PostMapping("/guardar")
    public String guardarCategoria(@ModelAttribute("categoria") Category categoria, Model model) {
        categoryService.guardarCategoria(categoria);
        model.addAttribute("listaCategorias", categoryService.listarCategorias());
        model.addAttribute("categoria", new Category());
        return "modules/category :: content";
    }

    // Eliminar
    @GetMapping("/eliminar/{id}")
    public String eliminarCategoria(@PathVariable Long id, Model model) {
        categoryService.eliminarCategoria(id);
        model.addAttribute("listaCategorias", categoryService.listarCategorias());
        model.addAttribute("categoria", new Category());
        return "modules/category :: content";
    }
}
