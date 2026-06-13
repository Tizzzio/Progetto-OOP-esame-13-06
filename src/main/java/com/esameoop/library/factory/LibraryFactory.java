package com.esameoop.library.factory;

import com.esameoop.library.domain.Book;
import com.esameoop.library.domain.CatalogBook;
import com.esameoop.library.domain.CatalogCategory;
import com.esameoop.library.domain.Loan;
import com.esameoop.library.domain.User;

import java.time.LocalDate;
import java.util.UUID;

// Factory: responsabilità unica di creare oggetti del dominio (separazione delle responsabilità).
// Usa UUID per gli id: semplice, distribuito e non richiede contatori centralizzati.
public final class LibraryFactory {

    public Book createBook(String title, String author, String isbn, String category) {
        return new Book(UUID.randomUUID().toString(), title, author, isbn, category);
    }

    public User createUser(String name, String email) {
        return new User(UUID.randomUUID().toString(), name, email);
    }

    // Calcola dueAt qui: la factory costruisce l'oggetto, le regole di business restano nel service
    public Loan createLoan(Book book, User user, int durationDays) {
        LocalDate today = LocalDate.now();
        return new Loan(UUID.randomUUID().toString(), book.id(), user.id(), today, today.plusDays(durationDays));
    }

    public CatalogCategory createCategory(String name) {
        return new CatalogCategory(name);
    }

    public CatalogBook createBookNode(Book book) {
        return new CatalogBook(book);
    }
}