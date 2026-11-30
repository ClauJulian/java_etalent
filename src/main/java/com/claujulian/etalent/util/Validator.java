package com.claujulian.etalent.util;

import java.math.BigDecimal;

public class Validator {

    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es un dato obligatorio.");
        }
    }

    public static void validatePrice(BigDecimal price) {
        if (price == null) {
            throw new IllegalArgumentException("El precio es un dato obligatorio.");
        }
        
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede tener un valor negativo.");
        }
    }

    public static void validateStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede tener un valor negativo.");
        }
    }
}
