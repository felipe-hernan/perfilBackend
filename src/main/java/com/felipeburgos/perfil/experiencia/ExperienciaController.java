package com.felipeburgos.perfil.experiencia;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/experiencias")
public class ExperienciaController {

    private final ExperienciaService service;

    public ExperienciaController(ExperienciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<ExperienciaResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ExperienciaResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public ResponseEntity<ExperienciaResponse> crear(@Valid @RequestBody ExperienciaRequest req) {
        ExperienciaResponse creada = service.crear(req);
        return ResponseEntity.created(URI.create("/api/experiencias/" + creada.id())).body(creada);
    }

    @PutMapping("/{id}")
    public ExperienciaResponse actualizar(@PathVariable Long id, @Valid @RequestBody ExperienciaRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        service.borrar(id);
    }
}