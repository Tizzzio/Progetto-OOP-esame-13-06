package com.esameoop.library.domain;

import com.esameoop.library.exception.ValidationException;

// Value object immutabile per l'utente; `record` rende esplicita l'immutabilità.
// Alternativa: validazione più avanzata (regex o libreria) se necessario.
public record User(String id, String name, String email) {

    // Costruttore compatto: validazione minima (controllo '@') sufficiente per il dominio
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