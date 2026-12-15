package com.repaso.controlleradvice;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

/**
 * EJERCICIOS 1 a 5: escribe aquí los @ExceptionHandler.
 * El método auxiliar build(...) ya construye la respuesta con el ErrorResponse estándar.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // TODO Ejercicio 1: ProductNotFoundException -> 404
    // TODO Ejercicio 2: OutOfStockException -> 409
    // TODO Ejercicio 3: MethodArgumentNotValidException -> 400 con {campo: mensaje}
    // TODO Ejercicio 4: HttpMessageNotReadableException y MethodArgumentTypeMismatchException -> 400
    // TODO Ejercicio 5: Exception -> 500 (red de seguridad)

    private ResponseEntity<ErrorResponse> build(HttpStatus status, String message, HttpServletRequest req) {
        ErrorResponse body = new ErrorResponse(status.value(), status.getReasonPhrase(), message,
                req.getRequestURI(), LocalDateTime.now());
        return ResponseEntity.status(status).body(body);
    }
}
