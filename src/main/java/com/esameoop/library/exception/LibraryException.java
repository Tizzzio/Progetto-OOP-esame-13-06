package com.esameoop.library.exception;

public class LibraryException extends RuntimeException {
    // Base exception per il progetto: usata per separare eccezioni di dominio da runtime generiche.
    // Permette alla UI di intercettare errori legati al dominio e mostrare messaggi controllati.
    public LibraryException(String message) {
        super(message);
    }

    public LibraryException(String message, Throwable cause) {
        super(message, cause);
    }
}