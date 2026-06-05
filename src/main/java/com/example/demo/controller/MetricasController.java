package com.example.demo.controller;

import com.example.demo.service.InteraccionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MetricasController {
    private final InteraccionService interaccionService;

    public MetricasController(InteraccionService interaccionService) {
        this.interaccionService = interaccionService;
    }

    @GetMapping("/metricas")
    public String metricas(Model model) {
        model.addAttribute("porCanal", interaccionService.interaccionesPorCanal());
        model.addAttribute("porEstado", interaccionService.personasPorEstado());
        return "metricas";
    }
}
