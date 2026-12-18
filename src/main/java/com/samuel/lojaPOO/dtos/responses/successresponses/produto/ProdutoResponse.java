package com.samuel.lojaPOO.dtos.responses.successresponses.produto;


import com.samuel.lojaPOO.model.categoria.Categoria;

import java.math.BigDecimal;
import java.util.UUID;

public record ProdutoResponse(
        UUID id,
        String codigo,
        String nome,
        BigDecimal preco,
        Categoria categoria
) {
}
