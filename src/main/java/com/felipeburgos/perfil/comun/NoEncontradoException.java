package com.felipeburgos.perfil.comun;

public class NoEncontradoException extends RuntimeException {

    public NoEncontradoException(String recurso, Long id) {
        super("No existe " + recurso + " con id " + id);
    }

    public NoEncontradoException(String mensaje) {
        super(mensaje);
    }
}