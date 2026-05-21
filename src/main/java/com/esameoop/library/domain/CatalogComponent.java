package com.esameoop.library.domain;

import java.util.List;

public interface CatalogComponent {

    String getName();

    List<Book> getBooks();

    default List<CatalogComponent> getChildren() {
        return List.of();
    }

    default void add(CatalogComponent component) {
        throw new UnsupportedOperationException("Operazione non supportata");
    }

    default void remove(CatalogComponent component) {
        throw new UnsupportedOperationException("Operazione non supportata");
    }
}