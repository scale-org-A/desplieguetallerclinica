package com.jdc.clinicapi.service;

import com.jdc.clinicapi.entity.PacienteEntity;
import java.util.List;
import java.util.Optional;

public interface IPacienteService {
    List<PacienteEntity> findAll();
    Optional<PacienteEntity> findById(Long id);
    PacienteEntity create(PacienteEntity paciente);
    PacienteEntity update(Long id, PacienteEntity paciente);
    void delete(Long id);
}
