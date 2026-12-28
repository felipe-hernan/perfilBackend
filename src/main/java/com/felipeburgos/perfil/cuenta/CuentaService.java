package com.felipeburgos.perfil.cuenta;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.felipeburgos.perfil.auth.Cuenta;
import com.felipeburgos.perfil.auth.CuentaRepository;
import com.felipeburgos.perfil.comun.NoEncontradoException;
import com.felipeburgos.perfil.comun.ReglaDeNegocioException;

@Service
@Transactional(readOnly = true)
public class CuentaService {

    private final CuentaRepository repository;
    private final PasswordEncoder passwordEncoder;

    public CuentaService(CuentaRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<CuentaResponse> listar() {
        return repository.findAll(Sort.by("id")).stream().map(CuentaResponse::de).toList();
    }

    @Transactional
    public CuentaResponse crear(CrearCuentaRequest req) {
        String email = req.email().trim().toLowerCase();
        if (repository.existsByEmail(email)) {
            throw ReglaDeNegocioException.conflicto("Ya existe una cuenta con el email " + email);
        }
        Cuenta c = new Cuenta();
        c.setEmail(email);
        c.setPasswordHash(passwordEncoder.encode(req.password()));
        c.setRol(req.rol());
        return CuentaResponse.de(repository.save(c));
    }

    @Transactional
    public CuentaResponse actualizar(Long id, ActualizarCuentaRequest req, String emailActual) {
        Cuenta c = buscar(id);
        noEsLaPropia(c, emailActual);
        c.setRol(req.rol());
        c.setActiva(req.activa());
        return CuentaResponse.de(c);
    }

    @Transactional
    public void borrar(Long id, String emailActual) {
        Cuenta c = buscar(id);
        noEsLaPropia(c, emailActual);
        repository.delete(c);
    }

    private Cuenta buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoEncontradoException("cuenta", id));
    }

    private void noEsLaPropia(Cuenta c, String emailActual) {
        if (c.getEmail().equals(emailActual)) {
            throw ReglaDeNegocioException.conflicto(
                    "No podés cambiar el rol, desactivar ni borrar tu propia cuenta");
        }
    }
}