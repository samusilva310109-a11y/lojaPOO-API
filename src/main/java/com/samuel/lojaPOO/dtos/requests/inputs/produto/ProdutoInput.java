package com.samuel.lojaPOO.dtos.requests.inputs.produto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.UUID;

public record ProdutoInput(
        @NotBlank(message = "[NOME] CAMPO OBRIGATÓRIO")
        String nome,

        @PositiveOrZero(message = "[VALOR_UNITARIO] VALOR INVÁLIDO: NEGATIVO")
        BigDecimal valorUnitario,

        @NotBlank(message = "[CODIGO] CAMPO OBRIGATÓRIO")
        String codigo,

        @NotNull(message = "[QUANTIDADE_ESTOQUE] CAMPO OBRIGATÓRIO")
        @Positive(message = "[QUANTIDADE_ESTOQUE] VALOR INVÁLIDO: NEGATIVO OU ZERO")
        Integer quantidadeEstoque,

        @NotBlank(message = "[DESCRIÇÃO] CAMPO OBRIGATÓRIO")
        String descricao,

        @NotNull(message = "[ID_CATEGORIA] CAMPO OBRIGATÓRIO")
        UUID idCategoria
) {
}
