package com.esameoop.library.service;

import com.esameoop.library.factory.LibraryFactory;
import com.esameoop.library.persistence.FileLibraryStorage;
import com.esameoop.library.repository.InMemoryBookRepository;
import com.esameoop.library.repository.InMemoryLoanRepository;
import com.esameoop.library.repository.InMemoryUserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.esameoop.library.exception.ValidationException;

class LibrarySearchTest {

    @TempDir
    Path tempDir;

    @Test
    void searchesBooksByKeyword() {
        var service = new LibraryService(
                new InMemoryBookRepository(),
                new InMemoryUserRepository(),
                new InMemoryLoanRepository(),
                new LibraryFactory(),
                new FileLibraryStorage(tempDir)
        );

        service.addBook("Effective Java", "Joshua Bloch", "isbn-10", "Programming");
        service.addBook("Clean Architecture", "Robert C. Martin", "isbn-11", "Architecture");

        assertEquals(1, service.searchBooks("Effective").size());
        assertEquals("Effective Java", service.searchBooks("Effective").get(0).title());
    }

    @Test
    void rejectsBlankKeyword() {
        var service = new LibraryService(
                new InMemoryBookRepository(),
                new InMemoryUserRepository(),
                new InMemoryLoanRepository(),
                new LibraryFactory(),
                new FileLibraryStorage(tempDir)
        );

        assertThrows(ValidationException.class, () -> service.searchBooks("   "));
    }
}