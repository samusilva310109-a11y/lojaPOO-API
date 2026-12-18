package com.samuel.lojaPOO.dtos.requests.inputs.categoria;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;

public record CategoriaInput(
        @NotBlank(message = "[NOME] CAMPO OBRIGATÓRIO")
        @Max(value = 25, message = "[NOME] MAXÍMO DE CARACTERES PERMITIDOS: 25")
        String nome,

        @NotBlank(message = "[SIGLA] CAMPO OBRIGATÓRIO")
        @Max(value = 5, message = "[SIGLA] MAXÍMO DE CARACTERES PERMITIDOS: 5")
        String sigla
) {
}
