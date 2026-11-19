package com.claujulian.etalent.exception;

public class DupplicateProductException extends RuntimeException {
    public DupplicateProductException(String mensaje) {
        super(mensaje);
    }
}
