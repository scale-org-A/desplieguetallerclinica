package com.jdc.clinicapi.service.implement;

import com.jdc.clinicapi.entity.PacienteEntity;
import com.jdc.clinicapi.repository.PacienteRepository;
import com.jdc.clinicapi.service.IPacienteService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PacienteService implements IPacienteService {

    private final PacienteRepository repo;

    public PacienteService(PacienteRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<PacienteEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<PacienteEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public PacienteEntity create(PacienteEntity paciente) {
        return repo.save(paciente);
    }

    @Override
    public PacienteEntity update(Long id, PacienteEntity paciente) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe el paciente con ID " + id);
        paciente.setIdpaciente(id);
        return repo.save(paciente);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe el paciente con ID " + id);
        repo.deleteById(id);
    }
}
