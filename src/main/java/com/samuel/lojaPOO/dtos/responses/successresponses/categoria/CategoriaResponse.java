package com.samuel.lojaPOO.dtos.responses.successresponses.categoria;

import java.util.UUID;


public record CategoriaResponse(
        UUID id,
        String nome,
        String sigla
) {
}
