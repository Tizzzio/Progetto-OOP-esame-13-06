package com.esameoop.library.strategy;

import com.esameoop.library.domain.Book;

/**
 * Strategy pattern per ricerca di libri.
 * Permette di cambiare facilmente il criterio di ricerca (keyword, advanced, ecc.)
 * senza modificare il servizio che la utilizza.
 */
public interface BookSearchStrategy {

    /**
     * Indica se il libro soddisfa il criterio di ricerca.
     */
    boolean matches(Book book);
}