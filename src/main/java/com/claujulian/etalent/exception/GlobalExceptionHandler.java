package com.claujulian.etalent.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> manejarNoEncontrado(ProductNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()); // 404
    }


    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<String> manejarStock(InsufficientStockException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400
    }


    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> manejarArgumentoInvalido(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage()); // 400
    }

    @ExceptionHandler(DupplicateProductException.class)
    public ResponseEntity<String> manejarDuplicado(DupplicateProductException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage()); // 409
    }

    @ExceptionHandler(PedidoNotFoundException.class)
    public ResponseEntity<String> manejarPedidoNoEncontrado(PedidoNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage()); // 404
    }
}
