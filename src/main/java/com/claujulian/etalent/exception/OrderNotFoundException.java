package com.claujulian.etalent.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String mensaje) {
        super(mensaje);
    }
}
