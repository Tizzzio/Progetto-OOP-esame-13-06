package com.esameoop.library.domain;

import java.util.List;

/**
 * Interfaccia comune per il Composite pattern.
 *
 * Le implementazioni possono essere "foglie" (es. CatalogBook) o "composite" (es. CatalogCategory).
 * I metodi di default permettono alle foglie di non dover implementare operazioni sui figli.
 *
 * Perché un'interfaccia con default methods?
 * - Vantaggio: non vincola l'ereditarietà (più flessibile di una classe astratta) e riduce il boilerplate
 *   nelle foglie che non gestiscono figli.
 * - Alternativa: classe astratta con implementazioni comuni; utile se si volessero campi condivisi,
 *   ma consuma l'unica ereditarietà disponibile in Java.
 */
public interface CatalogComponent {

    String getName();

    /**
     * Ritorna i libri associati a questo componente.
     * - In una foglia ritorna la lista con il singolo book.
     * - In un composito concatena i libri dei figli.
     */
    List<Book> getBooks();

    /**
     * Ritorna i figli; default vuoto per le foglie.
     */
    default List<CatalogComponent> getChildren() {
        return List.of();
    }

    /**
     * Operazioni di modifica sui figli; lanciate di default per foglie.
     */
    default void add(CatalogComponent component) {
        throw new UnsupportedOperationException("Operazione non supportata");
    }

    default void remove(CatalogComponent component) {
        throw new UnsupportedOperationException("Operazione non supportata");
    }
}