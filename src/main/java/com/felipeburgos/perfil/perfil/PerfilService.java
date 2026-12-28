package com.felipeburgos.perfil.perfil;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.felipeburgos.perfil.comun.NoEncontradoException;

@Service
@Transactional(readOnly = true)
public class PerfilService {

    private final PerfilRepository repository;

    public PerfilService(PerfilRepository repository) {
        this.repository = repository;
    }

    public PerfilResponse obtener() {
        return PerfilResponse.de(buscar());
    }

    @Transactional
    public PerfilResponse actualizar(PerfilRequest req) {
        Perfil p = buscar();
        p.setNombre(req.nombre().trim());
        p.setApellido(req.apellido().trim());
        p.setTitulo(vacioANull(req.titulo()));
        p.setProfesion(vacioANull(req.profesion()));
        p.setUbicacion(vacioANull(req.ubicacion()));
        p.setDescripcion(vacioANull(req.descripcion()));
        p.setImagenUrl(vacioANull(req.imagenUrl()));
        return PerfilResponse.de(p);
    }

    private Perfil buscar() {
        return repository.findFirstByOrderByIdAsc()
                .orElseThrow(() -> new NoEncontradoException("Todavía no hay un perfil cargado"));
    }

    private static String vacioANull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }
}