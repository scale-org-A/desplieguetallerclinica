package com.jdc.clinicapi.service.implement;

import com.jdc.clinicapi.entity.AgendaEntity;
import com.jdc.clinicapi.entity.AgendaEntity.AgendaId;
import com.jdc.clinicapi.repository.AgendaRepository;
import com.jdc.clinicapi.service.IAgendaService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AgendaService implements IAgendaService {

    private final AgendaRepository repo;

    public AgendaService(AgendaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<AgendaEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<AgendaEntity> findById(AgendaId id) {
        return repo.findById(id);
    }

    @Override
    public AgendaEntity create(AgendaEntity agenda) {
        return repo.save(agenda);
    }

    @Override
    public AgendaEntity update(AgendaId id, AgendaEntity agenda) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe la agenda con ese ID compuesto.");
        agenda.setId(id);
        return repo.save(agenda);
    }

    @Override
    public void delete(AgendaId id) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe la agenda con ese ID compuesto.");
        repo.deleteById(id);
    }
}
