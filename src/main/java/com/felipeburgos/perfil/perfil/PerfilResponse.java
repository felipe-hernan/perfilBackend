package com.felipeburgos.perfil.perfil;

public record PerfilResponse(
        String nombre, String apellido, String titulo, String profesion,
        String ubicacion, String descripcion, String imagenUrl) {

    static PerfilResponse de(Perfil p) {
        return new PerfilResponse(p.getNombre(), p.getApellido(), p.getTitulo(), p.getProfesion(),
                p.getUbicacion(), p.getDescripcion(), p.getImagenUrl());
    }
}