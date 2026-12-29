package com.jdc.clinicapi.service;

import com.jdc.clinicapi.entity.MedicoEntity;
import java.util.List;
import java.util.Optional;

public interface IMedicoService {
    List<MedicoEntity> findAll();
    Optional<MedicoEntity> findById(Long id);
    MedicoEntity create(MedicoEntity medico);
    MedicoEntity update(Long id, MedicoEntity medico);
    void delete(Long id);
}
