package com.samuel.lojaPOO.dtos.responses.successresponses;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public record ApiResponse<T>(
        Integer status,
        String mensagem,
        LocalDateTime data,
        T dados
) {


    public static <T> ResponseEntity<ApiResponse<T>> created(String mensagem, T dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(
                        201,
                        mensagem,
                        LocalDateTime.now(),
                        dados
                ));
    }

    public static <T> ResponseEntity<ApiResponse<T>> ok(
            String mensagem,
            T dados
    ) {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        mensagem,
                        LocalDateTime.now(),
                        dados
                )
        );
    }

    public static ResponseEntity<ApiResponse<Void>> deletedOk() {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        "ITEM EXCLUIDO COM SUCESSO",
                        LocalDateTime.now(),
                        null
                )
        );
    }

}
