package com.example.demo.controller;

import com.example.demo.service.CanalService;
import com.example.demo.service.InteraccionService;
import com.example.demo.service.PersonaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/interacciones")
public class InteraccionController {
    private final InteraccionService interaccionService;
    private final PersonaService personaService;
    private final CanalService canalService;

    public InteraccionController(InteraccionService interaccionService, PersonaService personaService, CanalService canalService) {
        this.interaccionService = interaccionService;
        this.personaService = personaService;
        this.canalService = canalService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false, defaultValue = "INTERESADO") String estado,
                         @RequestParam(required = false) String busqueda, Model model) {
        String estadoNormalizado = estado == null || estado.isBlank() ? "INTERESADO" : estado.toUpperCase();
        model.addAttribute("interacciones", interaccionService.listarAgrupadasPorPersona(estadoNormalizado, busqueda));
        model.addAttribute("estadoActual", estadoNormalizado);
        model.addAttribute("busqueda", busqueda);
        return "interaccion/listaInteracciones";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("canales", canalService.listarActivos());
        return "interaccion/nuevaInteraccion";
    }

    @PostMapping("/nueva")
    public String registrar(@RequestParam String perNombre,
                            @RequestParam String perApellido,
                            @RequestParam String perDNI,
                            @RequestParam("perCanalInicial_FK") Long perCanalInicialFK,
                            @RequestParam String perTelefono,
                            Model model) {
        try {
            interaccionService.registrarNueva(perNombre, perApellido, perDNI, perCanalInicialFK, perTelefono);
            return "redirect:/interacciones";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("canales", canalService.listarActivos());
            model.addAttribute("error", ex.getMessage());
            return "interaccion/nuevaInteraccion";
        }
    }

    @GetMapping("/persona/{personaId}/historial")
    public String historial(@PathVariable Long personaId, Model model) {
        model.addAttribute("persona", personaService.obtener(personaId));
        model.addAttribute("canales", canalService.listarActivos());
        model.addAttribute("historial", interaccionService.historialPersona(personaId));
        return "interaccion/historial";
    }

    @PostMapping("/persona/{personaId}/historial")
    public String guardarHistorial(@PathVariable Long personaId,
                                   @RequestParam Long canalId,
                                   @RequestParam String descripcion,
                                   Model model) {
        try {
            interaccionService.agregarHistorial(personaId, canalId, descripcion);
            return "redirect:/interacciones/persona/" + personaId + "/historial";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("persona", personaService.obtener(personaId));
            model.addAttribute("canales", canalService.listarActivos());
            model.addAttribute("historial", interaccionService.historialPersona(personaId));
            model.addAttribute("error", ex.getMessage());
            return "interaccion/historial";
        }
    }

    @PostMapping("/persona/{personaId}/descartar")
    public String descartar(@PathVariable Long personaId) {
        personaService.descartar(personaId);
        return "redirect:/interacciones?estado=INTERESADO";
    }

    @PostMapping("/persona/{personaId}/rescatar")
    public String rescatar(@PathVariable Long personaId) {
        personaService.rescatar(personaId);
        return "redirect:/interacciones?estado=DESCARTADO";
    }

    @GetMapping("/editar/{personaId}")
    public String editarInteraccion(@PathVariable Long personaId, Model model) {
        model.addAttribute("persona", personaService.obtener(personaId));
        return "interaccion/editarInteraccion";
    }

    @PostMapping("/actualizar")
    public String actualizarInteraccion(@RequestParam Long idPersona,
                                        @RequestParam String perNombre,
                                        @RequestParam String perApellido,
                                        @RequestParam String perDNI,
                                        Model model) {
        try {
            personaService.actualizarIdentidadInteraccion(idPersona, perNombre, perApellido, perDNI);
            return "redirect:/interacciones?estado=TODOS";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("persona", personaService.obtener(idPersona));
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("perNombre", perNombre);
            model.addAttribute("perApellido", perApellido);
            model.addAttribute("perDNI", perDNI);
            return "interaccion/editarInteraccion";
        }
    }
}
