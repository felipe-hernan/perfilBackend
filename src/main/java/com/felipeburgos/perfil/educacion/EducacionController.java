package com.felipeburgos.perfil.educacion;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/educaciones")
public class EducacionController {

    private final EducacionService service;

    public EducacionController(EducacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<EducacionResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public EducacionResponse obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public ResponseEntity<EducacionResponse> crear(@Valid @RequestBody EducacionRequest req) {
        EducacionResponse creada = service.crear(req);
        return ResponseEntity.created(URI.create("/api/educaciones/" + creada.id())).body(creada);
    }

    @PutMapping("/{id}")
    public EducacionResponse actualizar(@PathVariable Long id, @Valid @RequestBody EducacionRequest req) {
        return service.actualizar(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        service.borrar(id);
    }
}