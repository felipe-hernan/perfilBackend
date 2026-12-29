package com.felipeburgos.perfil.auth;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest req, HttpServletRequest request) {
        return service.login(req, request.getRemoteAddr());
    }

    @GetMapping("/yo")
    public YoResponse yo(@AuthenticationPrincipal Jwt jwt) {
        return new YoResponse(jwt.getSubject(), jwt.getClaimAsStringList("roles"), jwt.getExpiresAt());
    }
    @PutMapping("/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cambiarPassword(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody CambiarPasswordRequest req) {
        service.cambiarPassword(jwt.getSubject(), req);
    }
}