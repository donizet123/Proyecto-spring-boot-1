package com.marketapp.demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session) {
        // ✅ Verificamos si hay sesión
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/"; // Redirige al login si no está logueado
        }
        return "layout/base"; // Página principal
    }
}
