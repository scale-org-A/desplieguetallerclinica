package com.jdc.clinicapi.service.implement;

import com.jdc.clinicapi.entity.MedicoEntity;
import com.jdc.clinicapi.repository.MedicoRepository;
import com.jdc.clinicapi.service.IMedicoService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MedicoService implements IMedicoService {

    private final MedicoRepository repo;

    public MedicoService(MedicoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<MedicoEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<MedicoEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public MedicoEntity create(MedicoEntity medico) {
        return repo.save(medico);
    }

    @Override
    public MedicoEntity update(Long id, MedicoEntity medico) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe el médico con ID " + id);
        medico.setIdmedico(id);
        return repo.save(medico);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe el médico con ID " + id);
        repo.deleteById(id);
    }
}
