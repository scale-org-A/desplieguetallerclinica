package com.jdc.clinicapi.repository;

import com.jdc.clinicapi.entity.AgendaEntity;
import com.jdc.clinicapi.entity.AgendaEntity.AgendaId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendaRepository extends JpaRepository<AgendaEntity, AgendaId> {
}
