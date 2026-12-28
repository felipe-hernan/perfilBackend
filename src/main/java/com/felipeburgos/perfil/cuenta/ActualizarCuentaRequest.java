package com.felipeburgos.perfil.cuenta;

import com.felipeburgos.perfil.auth.Rol;
import jakarta.validation.constraints.NotNull;

public record ActualizarCuentaRequest(

        @NotNull(message = "El rol es obligatorio")
        Rol rol,

        @NotNull(message = "Indicá si la cuenta está activa")
        Boolean activa
) { }