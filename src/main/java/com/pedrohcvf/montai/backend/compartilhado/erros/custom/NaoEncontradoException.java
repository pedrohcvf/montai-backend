package com.pedrohcvf.montai.backend.compartilhado.erros.custom;

public class NaoEncontradoException extends RuntimeException {
    public NaoEncontradoException(String message) {
        super(message);
    }
}
