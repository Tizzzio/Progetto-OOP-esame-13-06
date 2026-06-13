package com.esameoop.library.repository;

import com.esameoop.library.domain.Book;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Repository per l'aggregazione e ricerca dei `Book`.
 *
 * Restituiamo `Optional` per le ricerche che possono fallire: forza il chiamante
 * a gestire esplicitamente il caso 'non trovato'.
 *
 * Metodi principali:
 * - `save` inserisce o aggiorna
 * - `findById` / `findByIsbn` cercano e ritornano `Optional`
 * - `findAll` ritorna una copia immutabile della collezione
 * - `replaceAll` è utile al caricamento iniziale dalla persistenza
 * - `clear` pulisce lo storage (usato nei test)
 *
 * Perché un'interfaccia? Permette di sostituire facilmente l'implementazione
 * (es. InMemoryBookRepository -> DatabaseBookRepository) senza modificare il service.
 */
public interface BookRepository {

    void save(Book book);

    Optional<Book> findById(String id);

    Optional<Book> findByIsbn(String isbn);

    List<Book> findAll();

    /**
     * Sostituisce completamente il contenuto del repository (usato al caricamento)
     */
    void replaceAll(Collection<Book> books);

    /**
     * Pulisce il repository; comodo per i test.
     */
    void clear();
}