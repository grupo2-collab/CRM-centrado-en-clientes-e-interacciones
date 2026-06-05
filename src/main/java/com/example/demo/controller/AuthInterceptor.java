package com.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String uri = request.getRequestURI();
        if (esRutaPublica(uri)) {
            return true;
        }
        if (Boolean.TRUE.equals(request.getSession().getAttribute("autenticado"))) {
            return true;
        }
        response.sendRedirect("/");
        return false;
    }

    private boolean esRutaPublica(String uri) {
        return uri.equals("/")
                || uri.equals("/login")
                || uri.startsWith("/css/")
                || uri.startsWith("/img/")
                || uri.startsWith("/h2-console")
                || uri.startsWith("/error")
                || uri.equals("/favicon.ico");
    }
}
