package com.esameoop.library.domain;

/**
 * Enumerazione che rappresenta lo stato di un prestito.
 */
public enum LoanStatus {
    ACTIVE("Attivo"),
    RETURNED("Restituito"),
    OVERDUE("Scaduto");

    private final String label;

    LoanStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
