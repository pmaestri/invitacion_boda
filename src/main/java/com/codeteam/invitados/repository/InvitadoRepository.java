package com.codeteam.invitados.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codeteam.invitados.domain.Invitado;

@Repository
public interface InvitadoRepository extends JpaRepository<Invitado, Long> {
}