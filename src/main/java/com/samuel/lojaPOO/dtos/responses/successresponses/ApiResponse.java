package com.samuel.lojaPOO.dtos.responses.successresponses;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public record ApiResponse<T>(
        String developerName,
        Integer status,
        String mensagem,
        LocalDateTime data,
        T dados
) {

    public static final String DEVELOPER_NAME = "Samuel Santos";

    public static <T> ResponseEntity<ApiResponse<T>> created(T dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(
                        DEVELOPER_NAME,
                        201,
                        "SUCCESS_CREATED",
                        LocalDateTime.now(),
                        dados
                ));
    }

    public static <T> ResponseEntity<ApiResponse<T>> ok(
            T dados
    ) {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        DEVELOPER_NAME,
                        200,
                        "SUCCESS",
                        LocalDateTime.now(),
                        dados
                )
        );
    }

    public static <T> ResponseEntity<ApiResponse<T>> updated(T dados) {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        DEVELOPER_NAME,
                        200,
                        "SUCCES_UPDATE",
                        LocalDateTime.now(),
                        dados
                )
        );
    }

    public static ResponseEntity<ApiResponse<Void>> deletedOk() {
        return ResponseEntity.ok(
                new ApiResponse<>(
                        DEVELOPER_NAME,
                        200,
                        "ITEM EXCLUIDO COM SUCESSO",
                        LocalDateTime.now(),
                        null
                )
        );
    }

}
