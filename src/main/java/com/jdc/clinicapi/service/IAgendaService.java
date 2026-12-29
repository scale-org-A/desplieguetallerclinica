package com.jdc.clinicapi.service;

import com.jdc.clinicapi.entity.AgendaEntity;
import com.jdc.clinicapi.entity.AgendaEntity.AgendaId;
import java.util.List;
import java.util.Optional;

public interface IAgendaService {
    List<AgendaEntity> findAll();
    Optional<AgendaEntity> findById(AgendaId id);
    AgendaEntity create(AgendaEntity agenda);
    AgendaEntity update(AgendaId id, AgendaEntity agenda);
    void delete(AgendaId id);
}
