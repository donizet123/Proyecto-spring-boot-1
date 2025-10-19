package com.marketapp.demo.controller;

import com.marketapp.demo.model.Product;
import com.marketapp.demo.service.ProductService;
import com.marketapp.demo.service.CategoryService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/modules/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String listarProductos(Model model) {
        model.addAttribute("listaProductos", productService.listarProductos());
        model.addAttribute("listaCategorias", categoryService.listarCategorias());
        model.addAttribute("producto", new Product());
        return "modules/product :: content";
    }

    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute("producto") Product producto, Model model) {
        productService.guardarProducto(producto);
        model.addAttribute("listaProductos", productService.listarProductos());
        model.addAttribute("listaCategorias", categoryService.listarCategorias());
        model.addAttribute("producto", new Product());
        return "modules/product :: content";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id, Model model) {
        productService.eliminarProducto(id);
        model.addAttribute("listaProductos", productService.listarProductos());
        model.addAttribute("listaCategorias", categoryService.listarCategorias());
        model.addAttribute("producto", new Product());
        return "modules/product :: content";
    }

    // GET /modules/product/api -> retorna lista de productos en JSON
    @GetMapping("/api")
    @ResponseBody
    public List<Product> listarProductosApi() {
        return productService.listarProductos();
    }

    
}
