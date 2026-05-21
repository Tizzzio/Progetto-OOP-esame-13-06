package com.esameoop.library.strategy;

import com.esameoop.library.domain.Book;

import java.util.List;

/**
 * Ordina i libri per ISBN.
 */
public final class ByIsbnSortStrategy implements BookSortStrategy {

    @Override
    public List<Book> sort(List<Book> books) {
        return books.stream()
                .sorted((b1, b2) -> b1.isbn().compareToIgnoreCase(b2.isbn()))
                .toList();
    }
}
