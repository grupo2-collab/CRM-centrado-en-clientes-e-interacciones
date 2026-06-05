package com.example.demo.controller;

import com.example.demo.model.Persona;
import com.example.demo.service.PersonaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/personas")
public class PersonaController {
    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String busqueda, Model model) {
        model.addAttribute("personas", personaService.listar(busqueda));
        model.addAttribute("busqueda", busqueda);
        return "persona/listaPersona";
    }

    @GetMapping("/{id}/compra")
    public String compra(@PathVariable Long id, Model model) {
        model.addAttribute("persona", personaService.prepararCompra(id));
        return "persona/compraForm";
    }

    @PostMapping("/{id}/compra")
    public String cerrarCompra(@PathVariable Long id,
                               @RequestParam String perDNI,
                               @RequestParam String perTelefono,
                               @RequestParam String perEmail,
                               @RequestParam String perDireccion,
                               Model model) {
        Persona persona = new Persona();
        persona.setDni(perDNI);
        persona.setCelular(perTelefono);
        persona.setCorreo(perEmail);
        persona.setDireccionEnvio(perDireccion);
        try {
            personaService.cerrarCompra(id, persona);
            return "redirect:/interacciones?estado=CLIENTE";
        } catch (IllegalArgumentException ex) {
            persona.setId(id);
            model.addAttribute("persona", persona);
            model.addAttribute("error", ex.getMessage());
            return "persona/compraForm";
        }
    }
}
