package com.felipeburgos.perfil.proyecto;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.felipeburgos.perfil.comun.NoEncontradoException;

@Service
@Transactional(readOnly = true)
public class ProyectoService {

    private final ProyectoRepository repository;

    public ProyectoService(ProyectoRepository repository) {
        this.repository = repository;
    }

    public List<ProyectoResponse> listar() {
        return repository.findAllByOrderByOrdenAsc().stream().map(ProyectoResponse::de).toList();
    }

    public ProyectoResponse obtener(Long id) {
        return ProyectoResponse.de(buscar(id));
    }

    @Transactional
    public ProyectoResponse crear(ProyectoRequest req) {
        Proyecto p = new Proyecto();
        aplicar(p, req);
        return ProyectoResponse.de(repository.save(p));
    }

    @Transactional
    public ProyectoResponse actualizar(Long id, ProyectoRequest req) {
        Proyecto p = buscar(id);
        aplicar(p, req);
        return ProyectoResponse.de(p);
    }

    @Transactional
    public void borrar(Long id) {
        repository.delete(buscar(id));
    }

    private Proyecto buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoEncontradoException("proyecto", id));
    }

    private void aplicar(Proyecto p, ProyectoRequest req) {
        p.setNombre(req.nombre().trim());
        p.setDescripcion(vacioANull(req.descripcion()));
        p.setAnio(req.anio());
        p.setImagenUrl(vacioANull(req.imagenUrl()));
        p.setLinkUrl(vacioANull(req.linkUrl()));
        p.setOrden(req.orden() != null ? req.orden() : 0);
    }

    private static String vacioANull(String s) {
        return (s == null || s.isBlank()) ? null : s.trim();
    }
}