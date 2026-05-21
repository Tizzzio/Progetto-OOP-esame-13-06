package com.esameoop.library.strategy;

import com.esameoop.library.domain.Book;

import java.util.List;

/**
 * Strategy pattern per l'ordinamento dei libri.
 * Permette di implementare diversi criteri di ordinamento in modo flessibile.
 */
public interface BookSortStrategy {

    /**
     * Ordina una lista di libri secondo il criterio implementato.
     *
     * @param books la lista di libri da ordinare
     * @return una lista ordinata secondo il criterio
     */
    List<Book> sort(List<Book> books);
}
