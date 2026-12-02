package com.pedrohcvf.montai.backend.identidade.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.util.Assert;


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

        Assert.hasText(nome, "Nome é obrigatório");
        Assert.hasText(email, "Email é obrigatório");
        Assert.hasText(senhaHash, "Senha é obrigatória");
        Assert.hasText(cpfCifrado, "CPF cifrado é obrigatório");
        Assert.hasText(cpfHash, "Hash do CPF é obrigatório");
        Assert.hasText(termosVersao, "Versão dos termos é obrigatória");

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
