package com.esameoop.library.strategy;

import com.esameoop.library.domain.Book;

import java.util.List;

/**
 * Ordina i libri per titolo (A-Z).
 */
public final class ByTitleSortStrategy implements BookSortStrategy {

    @Override
    public List<Book> sort(List<Book> books) {
        return books.stream()
                .sorted((b1, b2) -> b1.title().compareToIgnoreCase(b2.title()))
                .toList();
    }
}
