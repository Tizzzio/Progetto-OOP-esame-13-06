package com.esameoop.library.exception;

// Segnala che una risorsa non è stata trovata (es. libro o prestito). Usata per
// trasformare `Optional.empty()` in un errore esplicito a livello di service/UI.
public final class NotFoundException extends LibraryException {

    public NotFoundException(String message) {
        super(message);
    }
}