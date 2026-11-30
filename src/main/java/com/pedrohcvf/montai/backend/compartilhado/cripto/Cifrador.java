package com.pedrohcvf.montai.backend.compartilhado.cripto;

import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Arrays;
import java.util.Base64;

public class Cifrador {

    private final SecretKey chave;

    public Cifrador(byte[] bytesDaChave) {
        this.chave = new SecretKeySpec(bytesDaChave, "AES");
    }

    public String cifrar(String texto) {
        try {
            byte[] iv = new byte[12];
            new SecureRandom().nextBytes(iv);

            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, chave, new GCMParameterSpec(128, iv));
            byte[] cifrado = cipher.doFinal(texto.getBytes(StandardCharsets.UTF_8));

            byte[] tudo = ByteBuffer.allocate(iv.length + cifrado.length).put(iv).put(cifrado).array();
            return Base64.getEncoder().encodeToString(tudo);

        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Falha ao cifrar", e);
        }
    }

    public String decifrar(String textoCifrado){
        try {
            byte[] tudo = Base64.getDecoder().decode(textoCifrado);

            byte[] iv = Arrays.copyOfRange(tudo, 0, 12);
            byte[] cifrado = Arrays.copyOfRange(tudo,12, tudo.length);

            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, chave, new GCMParameterSpec(128, iv));

            byte[] original = cipher.doFinal(cifrado);
            return new String(original, StandardCharsets.UTF_8);
        } catch (GeneralSecurityException e){
            throw new IllegalStateException("Falha ao decifrar", e);
        }
    }

}
