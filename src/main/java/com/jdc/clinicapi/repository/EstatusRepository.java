package com.jdc.clinicapi.repository;

import com.jdc.clinicapi.entity.EstatusEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstatusRepository extends JpaRepository<EstatusEntity, Long> {
}
