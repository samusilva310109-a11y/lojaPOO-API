package com.samuel.lojaPOO.dtos.requests.inputs.produto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record ProdutoInput(
        @NotBlank(message = "O NOME É OBRIGATÓRIO")
        String nome,
        BigDecimal valorUnitario,
        @NotBlank(message = "É NECESSÁRIO QUE O PRODUTO TENHA UM CÓDIGO")
        String codigo,
        @Positive
        Integer quantidadeEstoque,
        String descricao,
        @NotNull
        UUID idCategoria
) {
}
