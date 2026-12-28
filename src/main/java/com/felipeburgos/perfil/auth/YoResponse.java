package com.felipeburgos.perfil.auth;

import java.time.Instant;
import java.util.List;

public record YoResponse(String email, List<String> roles, Instant expira) { }