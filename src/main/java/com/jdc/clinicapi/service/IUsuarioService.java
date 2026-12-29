package com.jdc.clinicapi.service;

import com.jdc.clinicapi.entity.UsuarioEntity;
import java.util.List;
import java.util.Optional;

public interface IUsuarioService {
    List<UsuarioEntity> findAll();
    Optional<UsuarioEntity> findById(Long id);
    UsuarioEntity create(UsuarioEntity usuario);
    UsuarioEntity update(Long id, UsuarioEntity usuario);
    void delete(Long id);
}
