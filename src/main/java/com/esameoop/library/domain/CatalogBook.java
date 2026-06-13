package com.esameoop.library.domain;

import java.util.List;

// Foglia del Composite: rappresenta un singolo Book nella gerarchia del catalogo.
// Non ha figli né operazioni di modifica sui figli; l'interfaccia fornisce
// implementazioni default per i metodi che non sono rilevanti.
public final class CatalogBook implements CatalogComponent {

    private final Book book;

    public CatalogBook(Book book) {
        this.book = book;
    }

    public Book getBook() {
        return book;
    }

    @Override
    public String getName() {
        return book.title();
    }

    @Override
    public List<Book> getBooks() {
        return List.of(book);
    }
}