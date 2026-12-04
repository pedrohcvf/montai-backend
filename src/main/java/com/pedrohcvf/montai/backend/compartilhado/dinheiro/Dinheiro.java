package com.pedrohcvf.montai.backend.compartilhado.dinheiro;

import org.springframework.util.Assert;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Dinheiro(BigDecimal valor) {

    // Valida (não nulo, não negativo) e padroniza com 2 casas decimais
    public Dinheiro {
        Assert.notNull(valor, "Valor é obrigatório");
        Assert.isTrue(valor.compareTo(BigDecimal.ZERO) >= 0, "Valor não pode ser negativo");
        valor = valor.setScale(2, RoundingMode.HALF_EVEN);
    }

    public Dinheiro somar(Dinheiro entrada){
        return new Dinheiro(this.valor.add(entrada.valor));
    }

    public Dinheiro subtrair(Dinheiro entrada){
        return new Dinheiro(this.valor.subtract(entrada.valor));
    }

    public Dinheiro percentual(BigDecimal porcentagem){
        return new Dinheiro(this.valor.multiply(porcentagem.divide(BigDecimal.valueOf(100))));
    }

}
