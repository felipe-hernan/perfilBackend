package com.felipeburgos.perfil.auth;

public record LoginResponse(String token, String tipo, long expiraEnSegundos, String email, String rol) { }