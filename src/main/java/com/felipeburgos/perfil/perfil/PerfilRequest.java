package com.felipeburgos.perfil.perfil;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PerfilRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre puede tener hasta 80 caracteres")
        String nombre,

        @NotBlank(message = "El apellido es obligatorio")
        @Size(max = 80, message = "El apellido puede tener hasta 80 caracteres")
        String apellido,

        @Size(max = 120, message = "El título puede tener hasta 120 caracteres")
        String titulo,

        @Size(max = 120, message = "La profesión puede tener hasta 120 caracteres")
        String profesion,

        @Size(max = 120, message = "La ubicación puede tener hasta 120 caracteres")
        String ubicacion,

        @Size(max = 1000, message = "La descripción puede tener hasta 1000 caracteres")
        String descripcion,

        @Size(max = 500, message = "La URL de la imagen puede tener hasta 500 caracteres")
        String imagenUrl
) { }