package com.pedrohcvf.montai.backend.identidade.repository;

import com.pedrohcvf.montai.backend.identidade.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {
    boolean existsByEmail(String email);
    boolean existsByCpfHash(String cpfHash);
}
