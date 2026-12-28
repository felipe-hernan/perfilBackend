package com.felipeburgos.perfil.educacion;

import jakarta.validation.constraints.*;

public record EducacionRequest(

        @NotBlank(message = "El título es obligatorio")
        @Size(max = 150, message = "El título puede tener hasta 150 caracteres")
        String titulo,

        @NotBlank(message = "La institución es obligatoria")
        @Size(max = 150, message = "La institución puede tener hasta 150 caracteres")
        String institucion,

        @NotNull(message = "El año de inicio es obligatorio")
        @Min(value = 1950, message = "El año de inicio no es válido")
        @Max(value = 2100, message = "El año de inicio no es válido")
        Integer anioInicio,

        @Min(value = 1950, message = "El año de fin no es válido")
        @Max(value = 2100, message = "El año de fin no es válido")
        Integer anioFin,

        @Size(max = 1000, message = "La descripción puede tener hasta 1000 caracteres")
        String descripcion,

        @Min(value = 0, message = "El orden no puede ser negativo")
        Integer orden
) {

    @AssertTrue(message = "El año de fin no puede ser anterior al de inicio")
    public boolean isPeriodoValido() {
        return anioInicio == null || anioFin == null || anioFin >= anioInicio;
    }
}