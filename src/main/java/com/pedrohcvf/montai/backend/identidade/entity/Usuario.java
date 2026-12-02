package com.pedrohcvf.montai.backend.identidade.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Table(name = "usuario")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nome;
    private String email;
    private String senhaHash;
    private String cpfCifrado;
    private String cpfHash;
    private LocalDateTime termosAceitosEm;
    private String termosVersao;
    private boolean emailConfirmado;
    private LocalDateTime criadoEm;

    public Usuario(String nome, String email, String senhaHash,
                   String cpfCifrado, String cpfHash, String termosVersao) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email é obrigatório");
        }
        if (senhaHash == null || senhaHash.isBlank()) {
            throw new IllegalArgumentException("Senha é obrigatória");
        }
        if (cpfCifrado == null || cpfCifrado.isBlank()) {
            throw new IllegalArgumentException("CPF cifrado é obrigatório");
        }
        if (cpfHash == null || cpfHash.isBlank()) {
            throw new IllegalArgumentException("Hash do CPF é obrigatório");
        }
        if (termosVersao == null || termosVersao.isBlank()) {
            throw new IllegalArgumentException("Versão dos termos é obrigatória");
        }

        this.nome = nome.strip();
        this.email = email.strip().toLowerCase();
        this.senhaHash = senhaHash;
        this.cpfCifrado = cpfCifrado;
        this.cpfHash = cpfHash;
        this.termosVersao = termosVersao;

        LocalDateTime agora = LocalDateTime.now();
        this.termosAceitosEm = agora;
        this.criadoEm = agora;
        this.emailConfirmado = false;
    }

}
