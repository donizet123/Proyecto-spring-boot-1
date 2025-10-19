package com.marketapp.demo.controller;

import com.marketapp.demo.model.User;
import com.marketapp.demo.service.UserService;
import com.marketapp.demo.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/modules/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleService roleService;

    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("listaUsuarios", userService.listarUsuarios());
        model.addAttribute("roles", roleService.listarRoles());
        model.addAttribute("usuario", new User());
        return "modules/user :: content"; // solo el fragmento
    }

    @PostMapping("/guardar")
    public String guardarUsuario(@ModelAttribute("usuario") User usuario, Model model) {
        userService.guardarUsuario(usuario);
        model.addAttribute("listaUsuarios", userService.listarUsuarios());
        model.addAttribute("roles", roleService.listarRoles());
        model.addAttribute("usuario", new User());
        return "modules/user :: content"; // solo el fragmento
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarUsuario(@PathVariable Long id, Model model) {
        userService.eliminarUsuario(id);
        model.addAttribute("listaUsuarios", userService.listarUsuarios());
        model.addAttribute("roles", roleService.listarRoles());
        model.addAttribute("usuario", new User());
        return "modules/user :: content"; // solo el fragmento
    }
}
