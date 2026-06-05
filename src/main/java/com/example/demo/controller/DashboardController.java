package com.example.demo.controller;

import com.example.demo.service.InteraccionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    private final InteraccionService interaccionService;

    public DashboardController(InteraccionService interaccionService) {
        this.interaccionService = interaccionService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("resumen", interaccionService.obtenerResumen());
        model.addAttribute("ultimasInteracciones", interaccionService.listarUltimas(5));
        return "main";
    }
}
