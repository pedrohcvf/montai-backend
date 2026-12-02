package com.pedrohcvf.montai.backend.compartilhado.cripto;

import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.Base64;

public class GeradorHash {

    private final SecretKey chave;

    public GeradorHash(byte[] bytesDaChave) {
        this.chave = new SecretKeySpec(bytesDaChave, "HmacSHA256");
    }

    public String gerar(String texto){
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(chave);

            byte[] resultado = mac.doFinal(texto.getBytes(StandardCharsets.UTF_8));

            return Base64.getEncoder().encodeToString(resultado);
        } catch (GeneralSecurityException e){
            throw new IllegalStateException("Falha ao gerar hash", e);
        }
    }
}
