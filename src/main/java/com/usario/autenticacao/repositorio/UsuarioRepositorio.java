package com.usario.autenticacao.repositorio;

import com.usario.autenticacao.entidade.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {
    Optional<Usuario>findByLogin(String login);
    boolean existsByLogin(String login);
    void deleteById(Long id);
}
