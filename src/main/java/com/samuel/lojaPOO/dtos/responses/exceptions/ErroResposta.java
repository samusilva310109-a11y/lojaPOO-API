package com.samuel.lojaPOO.dtos.responses.exceptions;

import java.time.LocalDateTime;

public record ErroResposta(
        int status,
        String mensagem,
        LocalDateTime data
) {
}
