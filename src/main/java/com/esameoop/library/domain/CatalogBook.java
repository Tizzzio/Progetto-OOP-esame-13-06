package com.esameoop.library.domain;

import java.util.List;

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