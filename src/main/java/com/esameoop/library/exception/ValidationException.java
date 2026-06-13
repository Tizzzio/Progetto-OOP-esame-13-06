package com.esameoop.library.exception;

// Eccezione per violazioni delle regole di validazione del dominio (invariante violata).
// Usata per input non validi e per prevenire stati inconsistente del dominio.
public final class ValidationException extends LibraryException {

    public ValidationException(String message) {
        super(message);
    }
}