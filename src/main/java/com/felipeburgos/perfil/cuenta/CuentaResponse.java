package com.felipeburgos.perfil.cuenta;

import java.time.Instant;

import com.felipeburgos.perfil.auth.Cuenta;
import com.felipeburgos.perfil.auth.Rol;

public record CuentaResponse(Long id, String email, Rol rol, boolean activa, Instant creadaEn) {

    static CuentaResponse de(Cuenta c) {
        return new CuentaResponse(c.getId(), c.getEmail(), c.getRol(), c.isActiva(), c.getCreadaEn());
    }
}