package com.pedrohcvf.montai.backend.compartilhado.cripto;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class GeradorHashTest {

    @Test
    void deveGerarOMesmoHashParaOMesmoTexto() {
        // Preparação
        byte[] chave = new byte[32];
        GeradorHash gerador = new GeradorHash(chave);

        // Execução
        String primeiro = gerador.gerar("123");
        String segundo = gerador.gerar("123");

        // Verificação
        assertEquals(primeiro, segundo);
    }

    @Test
    void chavesDiferentesGeramHashesDiferentes() {
        // Preparação
        byte[] chave1 = new byte[32];
        byte[] chave2 = new byte[32];
        Arrays.fill(chave2, (byte) 1);

        GeradorHash gerador1 = new GeradorHash(chave1);
        GeradorHash gerador2 = new GeradorHash(chave2);

        // Execução
        String hash1 = gerador1.gerar("123");
        String hash2 = gerador2.gerar("123");

        // Verificação
        assertNotEquals(hash1, hash2);
    }

}
