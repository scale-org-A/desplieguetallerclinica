package com.jdc.clinicapi.service;

import com.jdc.clinicapi.entity.CitaEntity;
import java.util.List;
import java.util.Optional;

public interface ICitaService {
    List<CitaEntity> findAll();
    Optional<CitaEntity> findById(Long id);
    CitaEntity create(CitaEntity cita);
    CitaEntity update(Long id, CitaEntity cita);
    void delete(Long id);
}
