package com.jdc.clinicapi.service.implement;

import com.jdc.clinicapi.entity.CitaEntity;
import com.jdc.clinicapi.repository.CitaRepository;
import com.jdc.clinicapi.service.ICitaService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CitaService implements ICitaService {

    private final CitaRepository repo;

    public CitaService(CitaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<CitaEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<CitaEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public CitaEntity create(CitaEntity cita) {
        return repo.save(cita);
    }

    @Override
    public CitaEntity update(Long id, CitaEntity cita) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe la cita con ID " + id);
        cita.setIdcita(id);
        return repo.save(cita);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe la cita con ID " + id);
        repo.deleteById(id);
    }
}
