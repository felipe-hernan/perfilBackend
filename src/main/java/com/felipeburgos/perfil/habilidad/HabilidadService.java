package com.felipeburgos.perfil.habilidad;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.felipeburgos.perfil.comun.NoEncontradoException;

@Service
@Transactional(readOnly = true)
public class HabilidadService {

    private final HabilidadRepository repository;

    public HabilidadService(HabilidadRepository repository) {
        this.repository = repository;
    }

    public List<HabilidadResponse> listar() {
        return repository.findAllByOrderByOrdenAsc()
                .stream()
                .map(HabilidadResponse::de)
                .toList();
    }

    public HabilidadResponse obtener(Long id) {
        return HabilidadResponse.de(buscar(id));
    }

    @Transactional
    public HabilidadResponse crear(HabilidadRequest req) {
        Habilidad h = new Habilidad();
        aplicar(h, req);
        return HabilidadResponse.de(repository.save(h));
    }

    @Transactional
    public HabilidadResponse actualizar(Long id, HabilidadRequest req) {
        Habilidad h = buscar(id);
        aplicar(h, req);
        return HabilidadResponse.de(h);   // dentro de la transacción, JPA guarda los cambios solo
    }

    @Transactional
    public void borrar(Long id) {
        repository.delete(buscar(id));
    }

    private Habilidad buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoEncontradoException("habilidad", id));
    }

    private void aplicar(Habilidad h, HabilidadRequest req) {
        h.setNombre(req.nombre().trim());
        h.setPorcentaje(req.porcentaje());
        h.setOrden(req.orden() != null ? req.orden() : 0);
    }
}