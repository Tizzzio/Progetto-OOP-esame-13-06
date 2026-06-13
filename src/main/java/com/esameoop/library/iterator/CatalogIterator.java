package com.esameoop.library.iterator;

import com.esameoop.library.domain.Book;
import com.esameoop.library.domain.CatalogComponent;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

// Lookahead iterator per il Composite: usa uno stack di `Iterator` (ArrayDeque)
// invece di java.util.Stack. Questo permette di riprendere l'attraversamento
// esattamente dove si era fermato in ogni livello.
public final class CatalogIterator implements Iterator<Book> {

    // ArrayDeque è preferito rispetto a Stack (più veloce, non sincronizzato)
    private final Deque<Iterator<CatalogComponent>> stack = new ArrayDeque<>();
    // Campo di lookahead: prossimo Book pronto per `next()`
    private Book nextBook;

    public CatalogIterator(CatalogComponent root) {
        stack.push(List.of(root).iterator());
        advance();
    }

    @Override
    public boolean hasNext() {
        return nextBook != null;
    }

    @Override
    public Book next() {
        if (nextBook == null) {
            throw new NoSuchElementException();
        }
        Book current = nextBook;
        advance();
        return current;
    }

    private void advance() {
        nextBook = null;
        while (!stack.isEmpty()) {
            Iterator<CatalogComponent> iterator = stack.peek();
            if (iterator.hasNext()) {
                CatalogComponent component = iterator.next();
                if (component.getChildren().isEmpty()) {
                    List<Book> books = component.getBooks();
                    if (!books.isEmpty()) {
                        nextBook = books.get(0);
                        return;
                    }
                } else {
                    // Se è una categoria, entra nel livello inferiore
                    stack.push(component.getChildren().iterator());
                }
            } else {
                stack.pop();
            }
        }
    }
}