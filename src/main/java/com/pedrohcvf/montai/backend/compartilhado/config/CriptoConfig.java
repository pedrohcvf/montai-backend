package com.pedrohcvf.montai.backend.compartilhado.config;

import com.pedrohcvf.montai.backend.compartilhado.cripto.Cifrador;
import com.pedrohcvf.montai.backend.compartilhado.cripto.GeradorHash;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Base64;

@Configuration
public class CriptoConfig {

    @Bean
    public Cifrador cifrador (@Value("${CHAVE_CIFRA_CPF}") String chave){
        return new Cifrador(Base64.getDecoder().decode(chave));
    }

    @Bean
    public GeradorHash geradorHash(@Value("${CHAVE_HASH_CPF}") String chave){
        return new GeradorHash(Base64.getDecoder().decode(chave));
    }
}
