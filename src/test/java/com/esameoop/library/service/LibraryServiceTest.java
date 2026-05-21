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

class LibraryServiceTest {

    @TempDir
    Path tempDir;

    @Test
    void canAddBookAndBorrowIt() {
        var service = new LibraryService(
                new InMemoryBookRepository(),
                new InMemoryUserRepository(),
                new InMemoryLoanRepository(),
                new LibraryFactory(),
                new FileLibraryStorage(tempDir)
        );

        var book = service.addBook("Domain-Driven Design", "Eric Evans", "isbn-1", "Software");
        var user = service.registerUser("Mario Rossi", "mario@example.com");
        var loan = service.borrowBook(book.id(), user.id());

        assertEquals(book.id(), loan.bookId());
    }
}