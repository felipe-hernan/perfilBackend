package com.felipeburgos.perfil.educacion;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.felipeburgos.perfil.comun.NoEncontradoException;

@Service
@Transactional(readOnly = true)
public class EducacionService {

    private final EducacionRepository repository;

    public EducacionService(EducacionRepository repository) {
        this.repository = repository;
    }

    public List<EducacionResponse> listar() {
        return repository.findAllByOrderByOrdenAsc().stream().map(EducacionResponse::de).toList();
    }

    public EducacionResponse obtener(Long id) {
        return EducacionResponse.de(buscar(id));
    }

    @Transactional
    public EducacionResponse crear(EducacionRequest req) {
        Educacion e = new Educacion();
        aplicar(e, req);
        return EducacionResponse.de(repository.save(e));
    }

    @Transactional
    public EducacionResponse actualizar(Long id, EducacionRequest req) {
        Educacion e = buscar(id);
        aplicar(e, req);
        return EducacionResponse.de(e);
    }

    @Transactional
    public void borrar(Long id) {
        repository.delete(buscar(id));
    }

    private Educacion buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoEncontradoException("educación", id));
    }

    private void aplicar(Educacion e, EducacionRequest req) {
        e.setTitulo(req.titulo().trim());
        e.setInstitucion(req.institucion().trim());
        e.setAnioInicio(req.anioInicio());
        e.setAnioFin(req.anioFin());
        e.setDescripcion(vacioANull(req.descripcion()));
        e.setOrden(req.orden() != null ? req.orden() : 0);
    }

    private static String vacioANull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }
}