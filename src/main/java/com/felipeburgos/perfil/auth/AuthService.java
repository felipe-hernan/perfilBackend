package com.felipeburgos.perfil.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.felipeburgos.perfil.comun.CredencialesInvalidasException;

@Service
public class AuthService {

    private final CuentaRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AuthService(CuentaRepository repository, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest req) {
        Cuenta cuenta = repository.findByEmail(req.email().trim().toLowerCase())
                .filter(Cuenta::isActiva)
                .filter(c -> passwordEncoder.matches(req.password(), c.getPasswordHash()))
                .orElseThrow(CredencialesInvalidasException::new);

        return new LoginResponse(
                tokenService.generar(cuenta),
                "Bearer",
                tokenService.getDuracion().toSeconds(),
                cuenta.getEmail(),
                cuenta.getRol().name());
    }
}