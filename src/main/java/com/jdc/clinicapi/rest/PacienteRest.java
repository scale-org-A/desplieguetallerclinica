package com.jdc.clinicapi.rest;

import com.jdc.clinicapi.entity.PacienteEntity;
import com.jdc.clinicapi.service.IPacienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin("*")
public class PacienteRest {

    private final IPacienteService service;

    public PacienteRest(IPacienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<PacienteEntity> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteEntity> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PacienteEntity> create(@RequestBody PacienteEntity paciente) {
        return ResponseEntity.ok(service.create(paciente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteEntity> update(@PathVariable Long id, @RequestBody PacienteEntity paciente) {
        if (service.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(service.update(id, paciente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
