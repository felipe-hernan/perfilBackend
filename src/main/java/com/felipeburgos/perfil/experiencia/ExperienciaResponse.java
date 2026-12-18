package com.felipeburgos.perfil.experiencia;

public record ExperienciaResponse(
        Long id, String cargo, Integer anioInicio, Integer anioFin,
        String descripcion, String logoUrl, Integer orden) {

    static ExperienciaResponse de(Experiencia e) {
        return new ExperienciaResponse(e.getId(), e.getCargo(), e.getAnioInicio(), e.getAnioFin(),
                e.getDescripcion(), e.getLogoUrl(), e.getOrden());
    }
}