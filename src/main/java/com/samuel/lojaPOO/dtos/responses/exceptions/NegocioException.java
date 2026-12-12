package com.samuel.lojaPOO.dtos.responses.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class NegocioException extends RuntimeException{

    private final HttpStatus status;

    public NegocioException(String message, HttpStatus status) {
        this.status = status;
        super(message);
    }
}
