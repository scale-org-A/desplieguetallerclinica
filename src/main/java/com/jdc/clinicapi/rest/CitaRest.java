package com.jdc.clinicapi.rest;

import com.jdc.clinicapi.entity.CitaEntity;
import com.jdc.clinicapi.service.ICitaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
@CrossOrigin("*")
public class CitaRest {

    private final ICitaService service;

    public CitaRest(ICitaService service) {
        this.service = service;
    }

    @GetMapping
    public List<CitaEntity> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaEntity> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CitaEntity> create(@RequestBody CitaEntity cita) {
        return ResponseEntity.ok(service.create(cita));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CitaEntity> update(@PathVariable Long id, @RequestBody CitaEntity cita) {
        if (service.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(service.update(id, cita));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
