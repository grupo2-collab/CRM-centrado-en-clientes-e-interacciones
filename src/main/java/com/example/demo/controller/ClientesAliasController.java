package com.example.demo.controller;

import com.example.demo.model.Persona;
import com.example.demo.service.PersonaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/clientes")
public class ClientesAliasController {
    private final PersonaService personaService;

    public ClientesAliasController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public String listarClientes(@RequestParam(required = false) String busqueda, Model model) {
        model.addAttribute("clientes", personaService.listarClientes(busqueda));
        model.addAttribute("busqueda", busqueda);
        return "cliente/listaClientes";
    }

    @GetMapping("/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", personaService.obtener(id));
        return "cliente/editarCliente";
    }

    @PostMapping("/descartar/{id}")
    public String descartarCliente(@PathVariable Long id) {
        personaService.descartar(id);
        return "redirect:/clientes";
    }

    @PostMapping("/actualizar")
    public String actualizarCliente(@RequestParam Long idPersona,
                                    @RequestParam String perDireccion,
                                    @RequestParam String perTelefono,
                                    @RequestParam String perEmail,
                                    Model model) {
        try {
            personaService.actualizarDatosCliente(idPersona, perDireccion, perTelefono, perEmail);
            return "redirect:/clientes";
        } catch (IllegalArgumentException ex) {
            Persona cliente = personaService.obtener(idPersona);
            cliente.setDireccionEnvio(perDireccion);
            cliente.setCelular(perTelefono);
            cliente.setCorreo(perEmail);
            model.addAttribute("cliente", cliente);
            model.addAttribute("error", ex.getMessage());
            return "cliente/editarCliente";
        }
    }
}
