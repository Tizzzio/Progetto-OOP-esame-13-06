package com.esameoop.library.domain;

import com.esameoop.library.exception.ValidationException;

public record User(String id, String name, String email) {

    public User {
        id = requireText(id, "id");
        name = requireText(name, "name");
        email = requireText(email, "email");
        if (!email.contains("@")) {
            throw new ValidationException("Email non valida");
        }
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException("Campo obbligatorio mancante: " + field);
        }
        return value.trim();
    }
}