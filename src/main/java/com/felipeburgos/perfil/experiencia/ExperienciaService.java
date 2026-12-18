package com.felipeburgos.perfil.experiencia;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.felipeburgos.perfil.comun.NoEncontradoException;

@Service
@Transactional(readOnly = true)
public class ExperienciaService {

    private final ExperienciaRepository repository;

    public ExperienciaService(ExperienciaRepository repository) {
        this.repository = repository;
    }

    public List<ExperienciaResponse> listar() {
        return repository.findAllByOrderByOrdenAsc().stream().map(ExperienciaResponse::de).toList();
    }

    public ExperienciaResponse obtener(Long id) {
        return ExperienciaResponse.de(buscar(id));
    }

    @Transactional
    public ExperienciaResponse crear(ExperienciaRequest req) {
        Experiencia e = new Experiencia();
        aplicar(e, req);
        return ExperienciaResponse.de(repository.save(e));
    }

    @Transactional
    public ExperienciaResponse actualizar(Long id, ExperienciaRequest req) {
        Experiencia e = buscar(id);
        aplicar(e, req);
        return ExperienciaResponse.de(e);
    }

    @Transactional
    public void borrar(Long id) {
        repository.delete(buscar(id));
    }

    private Experiencia buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoEncontradoException("experiencia", id));
    }

    private void aplicar(Experiencia e, ExperienciaRequest req) {
        e.setCargo(req.cargo().trim());
        e.setAnioInicio(req.anioInicio());
        e.setAnioFin(req.anioFin());
        e.setDescripcion(vacioANull(req.descripcion()));
        e.setLogoUrl(vacioANull(req.logoUrl()));
        e.setOrden(req.orden() != null ? req.orden() : 0);
    }

    private static String vacioANull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }
}