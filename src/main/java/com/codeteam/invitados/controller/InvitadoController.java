package com.codeteam.invitados.controller;

import com.codeteam.invitados.domain.Invitado;
import com.codeteam.invitados.service.InvitadoService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/invitados")
public class InvitadoController {

    private final InvitadoService service;

    public InvitadoController(InvitadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Invitado> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Invitado> get(@PathVariable Long id) {
        Invitado invitado = service.findById(id);
        if (invitado == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(invitado);
    }

    @PostMapping
    public ResponseEntity<Invitado> create(@Valid @RequestBody Invitado body) {
        Invitado saved = service.create(body);
        return ResponseEntity.created(URI.create("/api/invitados/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Invitado> update(@PathVariable Long id, @Valid @RequestBody Invitado body) {
        Invitado updated = service.update(id, body);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean ok = service.delete(id);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.noContent().build();
    }
}