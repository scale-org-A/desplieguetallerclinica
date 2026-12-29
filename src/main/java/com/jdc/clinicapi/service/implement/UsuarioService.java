package com.jdc.clinicapi.service.implement;

import com.jdc.clinicapi.entity.UsuarioEntity;
import com.jdc.clinicapi.repository.UsuarioRepository;
import com.jdc.clinicapi.service.IUsuarioService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements IUsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<UsuarioEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<UsuarioEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public UsuarioEntity create(UsuarioEntity usuario) {
        return repo.save(usuario);
    }

    @Override
    public UsuarioEntity update(Long id, UsuarioEntity usuario) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe el usuario con ID " + id);
        usuario.setIdusuario(id);
        return repo.save(usuario);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new IllegalArgumentException("No existe el usuario con ID " + id);
        repo.deleteById(id);
    }
}
