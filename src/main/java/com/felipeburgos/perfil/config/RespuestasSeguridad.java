package com.felipeburgos.perfil.config;

import java.io.IOException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

@Component
public class RespuestasSeguridad implements AuthenticationEntryPoint, AccessDeniedHandler {

    /** 401: falta el token, es inválido o venció. */
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException ex) throws IOException {
        response.setHeader("WWW-Authenticate", "Bearer");
        escribir(response, 401, "No autenticado",
                "Necesitás iniciar sesión, o tu sesión venció", request.getRequestURI());
    }

    /** 403: el token es válido, pero el rol no alcanza. */
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException ex) throws IOException {
        escribir(response, 403, "Sin permiso",
                "Tu rol no tiene permiso para esta operación", request.getRequestURI());
    }

    private void escribir(HttpServletResponse response, int estado, String titulo,
                          String detalle, String ruta) throws IOException {
        response.setStatus(estado);
        response.setContentType("application/problem+json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("""
                {"title":"%s","status":%d,"detail":"%s","instance":"%s"}"""
                .formatted(titulo, estado, detalle, ruta));
    }
}