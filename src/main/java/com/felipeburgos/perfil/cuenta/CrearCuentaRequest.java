package com.felipeburgos.perfil.cuenta;

import com.felipeburgos.perfil.auth.Rol;
import jakarta.validation.constraints.*;

public record CrearCuentaRequest(

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email no es válido")
        @Size(max = 160, message = "El email puede tener hasta 160 caracteres")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 10, max = 72, message = "La contraseña tiene que tener entre 10 y 72 caracteres")
        String password,

        @NotNull(message = "El rol es obligatorio")
        Rol rol
) { }