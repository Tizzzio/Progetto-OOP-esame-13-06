package com.esameoop.library.iterator;

import com.esameoop.library.domain.CatalogCategory;
import com.esameoop.library.factory.LibraryFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CatalogIteratorTest {

    @Test
    void iteratesBooksDepthFirst() {
        var factory = new LibraryFactory();
        CatalogCategory root = factory.createCategory("Root");
        CatalogCategory fiction = factory.createCategory("Fiction");
        fiction.add(factory.createBookNode(factory.createBook("Book A", "Author", "isbn-a", "Fiction")));
        fiction.add(factory.createBookNode(factory.createBook("Book B", "Author", "isbn-b", "Fiction")));
        root.add(fiction);

        var iterator = new CatalogIterator(root);

        assertEquals("Book A", iterator.next().title());
        assertEquals("Book B", iterator.next().title());
    }
}