package com.esameoop.library.repository;

import com.esameoop.library.domain.Book;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface BookRepository {

    void save(Book book);

    Optional<Book> findById(String id);

    Optional<Book> findByIsbn(String isbn);

    List<Book> findAll();

    void replaceAll(Collection<Book> books);

    void clear();
}