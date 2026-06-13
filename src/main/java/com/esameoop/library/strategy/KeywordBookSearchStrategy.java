package com.esameoop.library.strategy;

import com.esameoop.library.domain.Book;
import com.esameoop.library.exception.ValidationException;

public final class KeywordBookSearchStrategy implements BookSearchStrategy {

    private final String keyword;

    public KeywordBookSearchStrategy(String keyword) {
        // Validazione minima per evitare strategie inutili
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new ValidationException("Keyword di ricerca obbligatoria");
        }
        // Normalizziamo in lower-case per ricerche case-insensitive
        this.keyword = keyword.trim().toLowerCase();
    }

    @Override
    public boolean matches(Book book) {
        return contains(book.title())
                || contains(book.author())
                || contains(book.isbn())
                || contains(book.category());
    }

    private boolean contains(String value) {
        return value != null && value.toLowerCase().contains(keyword);
    }
}