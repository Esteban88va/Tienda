package com.sena.tienda.exceptions;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

/*
 * Clase que representa la respuesta de error de la API.
 * definimos la estructura de la respuesta de error que se enviará al cliente
 * cuando ocurra una excepción en la API.
 */
@Getter
@Builder
@AllArgsConstructor
public class ApiErrorResponse {

    static Object builder() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}

