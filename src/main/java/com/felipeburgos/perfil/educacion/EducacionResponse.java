package com.felipeburgos.perfil.educacion;

public record EducacionResponse(
        Long id, String titulo, String institucion, Integer anioInicio, Integer anioFin,
        String descripcion, Integer orden) {

    static EducacionResponse de(Educacion e) {
        return new EducacionResponse(e.getId(), e.getTitulo(), e.getInstitucion(),
                e.getAnioInicio(), e.getAnioFin(), e.getDescripcion(), e.getOrden());
    }
}