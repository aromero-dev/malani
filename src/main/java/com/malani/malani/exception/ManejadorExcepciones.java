package com.malani.malani.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.UncheckedIOException;
import java.util.Map;

@RestControllerAdvice
public class ManejadorExcepciones {

    @ExceptionHandler(InmuebleInvalidoException.class)
    public ResponseEntity<Map<String, String>> manejarInmuebleInvalido(InmuebleInvalidoException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("mensaje", e.getMessage()));
    }

    @ExceptionHandler(FotoInvalidaException.class)
    public ResponseEntity<Map<String, String>> manejarFotoInvalida(FotoInvalidaException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("mensaje", e.getMessage()));
    }

    @ExceptionHandler(InmuebleNoEncontradoException.class)
    public ResponseEntity<Map<String, String>> manejarNoEncontrado(InmuebleNoEncontradoException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("mensaje", e.getMessage()));
    }

    @ExceptionHandler(UncheckedIOException.class)
    public ResponseEntity<Map<String, String>> manejarFalloDeDisco(UncheckedIOException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("mensaje", "No se pudo guardar o borrar la foto. Intentá de nuevo."));
    }
}