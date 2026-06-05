package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    private static final String USUARIO_VALIDO = "admin";
    private static final String PASSWORD_VALIDO = "123456";

    @GetMapping({"/", "/login"})
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String autenticar(@RequestParam String correo,
                             @RequestParam String password,
                             HttpSession session,
                             Model model) {
        if (USUARIO_VALIDO.equals(correo) && PASSWORD_VALIDO.equals(password)) {
            session.setAttribute("autenticado", true);
            session.setAttribute("usuario", USUARIO_VALIDO);
            return "redirect:/dashboard";
        }
        model.addAttribute("error", "Usuario o contrasena incorrectos.");
        return "login";
    }

    @GetMapping("/logout")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
