package com.pedrohcvf.montai.backend.compartilhado.cripto;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class CifradorTest {

    @Test
    void deveDecifrarOQueFoiCifrado(){
        // Preparação
        byte[] chave = new byte[32];
        Cifrador cifrador = new Cifrador(chave);

        // Execução
        String cifrado = cifrador.cifrar("123");
        String decifrado = cifrador.decifrar(cifrado);

        // Verificação
        assertEquals("123", decifrado);
    }

    @Test
    void deveGerarCifrasDiferentesParaOMesmoTexto(){
        // Preparação
        byte[] chave = new byte[32];
        Cifrador cifrador = new Cifrador(chave);

        // Execução
        String primeira = cifrador.cifrar("123");
        String segunda = cifrador.cifrar("123");

        // Verificação
        assertNotEquals(primeira, segunda);
    }

    @Test
    void chaveErradaNaoAbreOCofre(){
        // Preparação
        byte[] chaveCerta = new byte[32];
        byte[] chaveErrada = new byte[32];
        Arrays.fill(chaveErrada, (byte) 1);
        Cifrador cifradorCerto = new Cifrador(chaveCerta);
        Cifrador cifradorErrado = new Cifrador(chaveErrada);

        // Execução
        String cifrado = cifradorCerto.cifrar("123");

        // Verificação
        assertThrows(IllegalStateException.class, () -> cifradorErrado.decifrar(cifrado));

    }
}
