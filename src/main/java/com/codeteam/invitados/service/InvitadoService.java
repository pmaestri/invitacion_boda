package com.codeteam.invitados.service;

import com.codeteam.invitados.domain.Invitado;
import com.codeteam.invitados.repository.InvitadoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class InvitadoService {

    private final InvitadoRepository repository;

    public InvitadoService(InvitadoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Invitado> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Invitado findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Invitado create(Invitado invitado) {
        invitado.setId(null);
        return repository.save(invitado);
    }

    public Invitado update(Long id, Invitado data) {
        Invitado existing = repository.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setNombre(data.getNombre());
        existing.setApellido(data.getApellido());
        existing.setAsistire(data.getAsistire());
        existing.setCancion(data.getCancion());
        // updated se maneja con @PreUpdate
        return repository.save(existing);
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}