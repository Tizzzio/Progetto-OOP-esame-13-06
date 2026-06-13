package com.esameoop.library.repository;

import com.esameoop.library.domain.Book;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Repository in-memory per i test e demo: conserva ordine tramite LinkedHashMap.
// Alternativa: persistere su DB o usare strutture concorrenti se serve thread-safety.
public final class InMemoryBookRepository implements BookRepository {

    // LinkedHashMap mantiene l'ordine di inserimento per listBooks()
    private final Map<String, Book> booksById = new LinkedHashMap<>();

    @Override
    public void save(Book book) {
        booksById.put(book.id(), book);
    }

    @Override
    public Optional<Book> findById(String id) {
        return Optional.ofNullable(booksById.get(id));
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return booksById.values().stream().filter(book -> book.isbn().equalsIgnoreCase(isbn)).findFirst();
    }

    @Override
    public List<Book> findAll() {
        return List.copyOf(booksById.values());
    }

    @Override
    public void replaceAll(Collection<Book> books) {
        booksById.clear();
        for (Book book : books) {
            booksById.put(book.id(), book);
        }
    }

    @Override
    public void clear() {
        booksById.clear();
    }
}