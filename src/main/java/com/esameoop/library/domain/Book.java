package com.esameoop.library.domain;

import com.esameoop.library.exception.ValidationException;

// Value object immutabile: `record` riduce boilerplate (equals/hashCode/toString)
// Alternativa: classe finale con campi final o Lombok `@Value` (aggiunge dipendenza).
public record Book(String id, String title, String author, String isbn, String category) {

    // Costruttore compatto: valida i campi per garantire l'invariante del dominio
    public Book {
        id = requireText(id, "id");
        title = requireText(title, "title");
        author = requireText(author, "author");
        isbn = requireText(isbn, "isbn");
        category = requireText(category, "category");
    }

    public String displayLabel() {
        return title + " by " + author + " [" + isbn + "]";
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException("Campo obbligatorio mancante: " + field);
        }
        return value.trim();
    }
}