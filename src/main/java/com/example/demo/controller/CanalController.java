package com.example.demo.controller;

import com.example.demo.model.Canal;
import com.example.demo.service.CanalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/canales")
public class CanalController {
    private final CanalService canalService;

    public CanalController(CanalService canalService) {
        this.canalService = canalService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("canales", canalService.listarTodos());
        model.addAttribute("canal", new Canal());
        return "canal/canales";
    }

    @PostMapping
    public String guardar(@ModelAttribute Canal canal) {
        canalService.guardar(canal);
        return "redirect:/canales";
    }
}
