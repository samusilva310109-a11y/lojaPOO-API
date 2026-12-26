package com.samuel.lojaPOO.dtos.responses.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> handlerNegocioException(RecursoNaoEncontradoException ex) {
        ErroResposta erro = new ErroResposta(
                ex.getStatus().value(),
                ex.getMessage(),
                LocalDateTime.now()
        );

        return ResponseEntity.status(ex.getStatus()).body(erro);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> invalidArgumentHandler(MethodArgumentNotValidException ex) {
        String mensagem = ex.getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.joining(" | "));

        var responseError = new ErroResposta(
                ex.getStatusCode().value(),
                mensagem,
                LocalDateTime.now()
        );

        return ResponseEntity.status(ex.getStatusCode()).body(responseError);
    }
}
