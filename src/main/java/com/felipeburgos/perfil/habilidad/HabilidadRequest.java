package com.felipeburgos.perfil.habilidad;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record HabilidadRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 60, message = "El nombre puede tener hasta 60 caracteres")
        String nombre,

        @NotNull(message = "El porcentaje es obligatorio")
        @Min(value = 0, message = "El porcentaje no puede ser menor a 0")
        @Max(value = 100, message = "El porcentaje no puede ser mayor a 100")
        Integer porcentaje,

        @Min(value = 0, message = "El orden no puede ser negativo")
        Integer orden
) { }