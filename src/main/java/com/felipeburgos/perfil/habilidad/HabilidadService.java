package com.felipeburgos.perfil.habilidad;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
}