package com.felipeburgos.perfil.proyecto;

public record ProyectoResponse(
        Long id, String nombre, String descripcion, Integer anio,
        String imagenUrl, String linkUrl, Integer orden) {

    static ProyectoResponse de(Proyecto p) {
        return new ProyectoResponse(p.getId(), p.getNombre(), p.getDescripcion(), p.getAnio(),
                p.getImagenUrl(), p.getLinkUrl(), p.getOrden());
    }
}