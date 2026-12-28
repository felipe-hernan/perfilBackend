package com.felipeburgos.perfil.comun;

import org.springframework.http.HttpStatus;

public class ReglaDeNegocioException extends RuntimeException {

    private final HttpStatus estado;
    private final String titulo;

    public ReglaDeNegocioException(HttpStatus estado, String titulo, String mensaje) {
        super(mensaje);
        this.estado = estado;
        this.titulo = titulo;
    }

    public static ReglaDeNegocioException conflicto(String mensaje) {
        return new ReglaDeNegocioException(HttpStatus.CONFLICT, "Conflicto", mensaje);
    }

    public static ReglaDeNegocioException invalida(String mensaje) {
        return new ReglaDeNegocioException(HttpStatus.BAD_REQUEST, "Operación inválida", mensaje);
    }

    public HttpStatus getEstado() {
        return estado;
    }

    public String getTitulo() {
        return titulo;
    }
}