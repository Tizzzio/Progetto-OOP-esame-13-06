package com.esameoop.library.strategy;

import com.esameoop.library.domain.Book;

import java.util.List;

/**
 * Ordina i libri per autore (A-Z).
 */
public final class ByAuthorSortStrategy implements BookSortStrategy {

    @Override
    public List<Book> sort(List<Book> books) {
        return books.stream()
                .sorted((b1, b2) -> b1.author().compareToIgnoreCase(b2.author()))
                .toList();
    }
}
