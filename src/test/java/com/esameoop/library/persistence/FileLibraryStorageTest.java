package com.esameoop.library.persistence;

import com.esameoop.library.domain.Book;
import com.esameoop.library.domain.Loan;
import com.esameoop.library.domain.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FileLibraryStorageTest {

    @TempDir
    Path tempDir;

    @Test
    void roundTripsBooksUsersAndLoans() {
        var storage = new FileLibraryStorage(tempDir);

        Book book = new Book("book-1", "Effective Java", "Joshua Bloch", "isbn-1", "Programming");
        User user = new User("user-1", "Mario Rossi", "mario@example.com");
        Loan loan = new Loan("loan-1", "book-1", "user-1", LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 9));
        loan.markReturned(LocalDate.of(2026, 1, 20));

        storage.saveBooks(java.util.List.of(book));
        storage.saveUsers(java.util.List.of(user));
        storage.saveLoans(java.util.List.of(loan));

        assertEquals(book, storage.loadBooks().get(0));
        assertEquals(user, storage.loadUsers().get(0));
        assertEquals(loan.id(), storage.loadLoans().get(0).id());
        assertEquals(loan.returnedAt(), storage.loadLoans().get(0).returnedAt());
    }
}