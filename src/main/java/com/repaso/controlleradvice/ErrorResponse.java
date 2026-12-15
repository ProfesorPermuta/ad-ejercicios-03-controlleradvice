package com.repaso.controlleradvice;

import java.time.LocalDateTime;

/** Estructura estándar de error de la API. YA ESTÁ HECHA. */
public record ErrorResponse(int status, String error, String message, String path, LocalDateTime timestamp) {}
