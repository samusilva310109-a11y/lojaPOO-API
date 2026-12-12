package com.samuel.lojaPOO.dtos.requests.inputs.produto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProdutoInput(
        @NotBlank(message = "O NOME É OBRIGATÓRIO")
        String nome,
        BigDecimal valorUnitario,
        @NotBlank(message = "É NECESSÁRIO QUE O PRODUTO TENHA UM CÓDIGO")
        String codigo,
        @Positive
        Integer quantidadeEstoque,
        String descricao
) {
}
