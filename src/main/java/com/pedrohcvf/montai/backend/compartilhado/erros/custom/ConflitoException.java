package com.pedrohcvf.montai.backend.compartilhado.erros.custom;

public class ConflitoException extends RuntimeException {
    public ConflitoException(String message) {
        super(message);
    }
}
