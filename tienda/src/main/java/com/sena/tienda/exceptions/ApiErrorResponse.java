package com.sena.tienda.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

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

    private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

    
    // Colección de errores asociados a los campos
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private final Map<String, String> errores;
}

