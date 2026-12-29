package com.jdc.clinicapi.repository;

import com.jdc.clinicapi.entity.*;
import com.jdc.clinicapi.entity.AgendaEntity.AgendaId;
import org.springframework.data.jpa.repository.JpaRepository;

// Uno por archivo:

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {
}
