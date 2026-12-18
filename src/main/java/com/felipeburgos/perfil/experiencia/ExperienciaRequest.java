package com.felipeburgos.perfil.experiencia;

import jakarta.validation.constraints.*;

public record ExperienciaRequest(

        @NotBlank(message = "El cargo es obligatorio")
        @Size(max = 120, message = "El cargo puede tener hasta 120 caracteres")
        String cargo,

        @NotNull(message = "El año de inicio es obligatorio")
        @Min(value = 1950, message = "El año de inicio no es válido")
        @Max(value = 2100, message = "El año de inicio no es válido")
        Integer anioInicio,

        @Min(value = 1950, message = "El año de fin no es válido")
        @Max(value = 2100, message = "El año de fin no es válido")
        Integer anioFin,

        @Size(max = 1000, message = "La descripción puede tener hasta 1000 caracteres")
        String descripcion,

        @Size(max = 500, message = "La URL del logo puede tener hasta 500 caracteres")
        String logoUrl,

        @Min(value = 0, message = "El orden no puede ser negativo")
        Integer orden
) {

    @AssertTrue(message = "El año de fin no puede ser anterior al de inicio")
    public boolean isPeriodoValido() {
        return anioInicio == null || anioFin == null || anioFin >= anioInicio;
    }
}