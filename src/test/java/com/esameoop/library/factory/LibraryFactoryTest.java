package com.esameoop.library.factory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class LibraryFactoryTest {

    @Test
    void createsBookWithMandatoryFields() {
        var factory = new LibraryFactory();
        var book = factory.createBook("Clean Code", "Robert C. Martin", "123", "Software");

        assertNotNull(book.id());
        assertEquals("Clean Code", book.title());
    }
}