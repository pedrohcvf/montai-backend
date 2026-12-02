package com.pedrohcvf.montai.backend.identidade.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    private String senha_hash;
    private String cpfCifrado;
    private String cpfHash;
    private LocalDateTime termosAceitosEm;
    private String termosVersao;
    private boolean emailConfirmado;
    private LocalDateTime criadoEm;

}
