package com.felipeburgos.perfil.habilidad;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/habilidades")
public class HabilidadController {

    private final HabilidadService service;

    public HabilidadController(HabilidadService service) {
        this.service = service;
    }

    @GetMapping
    public List<HabilidadResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public HabilidadResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public ResponseEntity<HabilidadResponse> crear(@Valid @RequestBody HabilidadRequest req) {
        HabilidadResponse creada = service.crear(req);
        return ResponseEntity.created(URI.create("/api/habilidades/" + creada.id())).body(creada);
    }

    @PutMapping("/{id}")
    public HabilidadResponse actualizar(@PathVariable Long id, @Valid @RequestBody HabilidadRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        service.borrar(id);
    }
}