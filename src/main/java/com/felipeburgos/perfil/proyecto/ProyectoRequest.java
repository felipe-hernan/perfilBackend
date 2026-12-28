package com.felipeburgos.perfil.proyecto;

import jakarta.validation.constraints.*;

public record ProyectoRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 150, message = "El nombre puede tener hasta 150 caracteres")
        String nombre,

        @Size(max = 1000, message = "La descripción puede tener hasta 1000 caracteres")
        String descripcion,

        @NotNull(message = "El año es obligatorio")
        @Min(value = 1950, message = "El año no es válido")
        @Max(value = 2100, message = "El año no es válido")
        Integer anio,

        @Size(max = 500, message = "La URL de la imagen puede tener hasta 500 caracteres")
        String imagenUrl,

        @Size(max = 500, message = "El link puede tener hasta 500 caracteres")
        @Pattern(regexp = "^$|^https?://.*", message = "El link tiene que empezar con http:// o https://")
        String linkUrl,

        @Min(value = 0, message = "El orden no puede ser negativo")
        Integer orden
) { }