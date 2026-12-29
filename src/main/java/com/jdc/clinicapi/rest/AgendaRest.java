package com.jdc.clinicapi.rest;

import com.jdc.clinicapi.entity.AgendaEntity;
import com.jdc.clinicapi.entity.AgendaEntity.AgendaId;
import com.jdc.clinicapi.service.IAgendaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/agendas")
@CrossOrigin("*")
public class AgendaRest {

    private final IAgendaService service;

    public AgendaRest(IAgendaService service) {
        this.service = service;
    }

    @GetMapping
    public List<AgendaEntity> all() {
        return service.findAll();
    }

    @GetMapping("/{idcita}/{idpaciente}")
    public ResponseEntity<AgendaEntity> get(@PathVariable Long idcita, @PathVariable Long idpaciente) {
        AgendaId id = new AgendaId(idcita, idpaciente);
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AgendaEntity> create(@RequestBody AgendaEntity agenda) {
        return ResponseEntity.ok(service.create(agenda));
    }

    @PutMapping("/{idcita}/{idpaciente}")
    public ResponseEntity<AgendaEntity> update(@PathVariable Long idcita, @PathVariable Long idpaciente,
                                               @RequestBody AgendaEntity agenda) {
        AgendaId id = new AgendaId(idcita, idpaciente);
        if (service.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(service.update(id, agenda));
    }

    @DeleteMapping("/{idcita}/{idpaciente}")
    public ResponseEntity<Void> delete(@PathVariable Long idcita, @PathVariable Long idpaciente) {
        service.delete(new AgendaId(idcita, idpaciente));
        return ResponseEntity.noContent().build();
    }
}
