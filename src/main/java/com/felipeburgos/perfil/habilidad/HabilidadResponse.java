package com.felipeburgos.perfil.habilidad;

public record HabilidadResponse(Long id, String nombre, Integer porcentaje, Integer orden) {

    static HabilidadResponse de(Habilidad h) {
        return new HabilidadResponse(h.getId(), h.getNombre(), h.getPorcentaje(), h.getOrden());
    }
}