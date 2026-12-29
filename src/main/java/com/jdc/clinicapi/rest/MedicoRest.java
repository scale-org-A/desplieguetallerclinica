package com.jdc.clinicapi.rest;

import com.jdc.clinicapi.entity.MedicoEntity;
import com.jdc.clinicapi.service.IMedicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicos")
@CrossOrigin("*")
public class MedicoRest {

    private final IMedicoService service;

    public MedicoRest(IMedicoService service) {
        this.service = service;
    }

    @GetMapping
    public List<MedicoEntity> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoEntity> get(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MedicoEntity> create(@RequestBody MedicoEntity medico) {
        return ResponseEntity.ok(service.create(medico));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicoEntity> update(@PathVariable Long id, @RequestBody MedicoEntity medico) {
        if (service.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(service.update(id, medico));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
