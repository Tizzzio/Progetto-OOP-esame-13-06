package com.esameoop.library.domain;

import com.esameoop.library.exception.ValidationException;

import java.time.LocalDate;

// Prestito: non è un `record` perché ha stato mutabile (`returnedAt` cambia alla restituzione).
// Alternativa immutabile: creare una nuova istanza Loan alla restituzione (stile functional),
// ma qui si preferisce mutabilità locale per semplicità.
public final class Loan {

    private final String id;
    private final String bookId;
    private final String userId;
    private final LocalDate borrowedAt;
    private final LocalDate dueAt;
    // Campo mutabile: null se non restituito
    private LocalDate returnedAt;

    public Loan(String id, String bookId, String userId, LocalDate borrowedAt, LocalDate dueAt) {
        this.id = requireText(id, "id");
        this.bookId = requireText(bookId, "bookId");
        this.userId = requireText(userId, "userId");
        this.borrowedAt = requireNonNull(borrowedAt, "borrowedAt");
        this.dueAt = requireNonNull(dueAt, "dueAt");
    }

    /**
     * Restituisce lo stato attuale del prestito.
     * @return RETURNED se restituito, OVERDUE se scaduto non restituito, ACTIVE altrimenti
     */
    public LoanStatus getStatus() {
        if (returnedAt != null) {
            return LoanStatus.RETURNED;
        }
        if (LocalDate.now().isAfter(dueAt)) {
            return LoanStatus.OVERDUE;
        }
        return LoanStatus.ACTIVE;
    }

    public String id() {
        return id;
    }

    public String bookId() {
        return bookId;
    }

    public String userId() {
        return userId;
    }

    public LocalDate borrowedAt() {
        return borrowedAt;
    }

    public LocalDate dueAt() {
        return dueAt;
    }

    public LocalDate returnedAt() {
        return returnedAt;
    }

    public boolean isOpen() {
        return returnedAt == null;
    }

    public void markReturned(LocalDate returnedAt) {
        // Protegge da doppia restituzione (domain guard)
        if (!isOpen()) {
            throw new ValidationException("Prestito già chiuso");
        }
        this.returnedAt = requireNonNull(returnedAt, "returnedAt");
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException("Campo obbligatorio mancante: " + field);
        }
        return value.trim();
    }

    private static LocalDate requireNonNull(LocalDate value, String field) {
        if (value == null) {
            throw new ValidationException("Campo obbligatorio mancante: " + field);
        }
        return value;
    }
}