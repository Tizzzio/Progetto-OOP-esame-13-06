package com.esameoop.library.persistence;

import com.esameoop.library.domain.Book;
import com.esameoop.library.domain.Loan;
import com.esameoop.library.domain.User;
import com.esameoop.library.exception.LibraryException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Base64;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

// Persistenza su file di testo: semplice, zero dipendenze, adatto a demo/didattica.
// Usa Base64+pipe per proteggere i separatori dai caratteri speciali nei campi.
public final class FileLibraryStorage {

    private static final String BOOKS_FILE = "books.txt";
    private static final String USERS_FILE = "users.txt";
    private static final String LOANS_FILE = "loans.txt";

    // Base directory (es. Path.of("data")). Alternativa: risorse classpath o DB.
    private final Path baseDirectory;

    public FileLibraryStorage(Path baseDirectory) {
        this.baseDirectory = baseDirectory;
    }

    public void saveBooks(Collection<Book> books) {
        writeLines(bookFile(), books.stream().map(FileLibraryStorage::serializeBook).toList());
    }

    public List<Book> loadBooks() {
        return readLines(bookFile()).stream().map(FileLibraryStorage::deserializeBook).toList();
    }

    public void saveUsers(Collection<User> users) {
        writeLines(userFile(), users.stream().map(FileLibraryStorage::serializeUser).toList());
    }

    public List<User> loadUsers() {
        return readLines(userFile()).stream().map(FileLibraryStorage::deserializeUser).toList();
    }

    public void saveLoans(Collection<Loan> loans) {
        writeLines(loanFile(), loans.stream().map(FileLibraryStorage::serializeLoan).toList());
    }

    public List<Loan> loadLoans() {
        return readLines(loanFile()).stream().map(FileLibraryStorage::deserializeLoan).toList();
    }

    private Path bookFile() {
        return baseDirectory.resolve(BOOKS_FILE);
    }

    private Path userFile() {
        return baseDirectory.resolve(USERS_FILE);
    }

    private Path loanFile() {
        return baseDirectory.resolve(LOANS_FILE);
    }

    private void writeLines(Path file, List<String> lines) {
        try {
            Files.createDirectories(baseDirectory);
            Files.write(file, lines, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new LibraryException("Impossibile salvare i dati", exception);
        }
    }

    private List<String> readLines(Path file) {
        try {
            if (!Files.exists(file)) {
                return List.of();
            }
            return Files.readAllLines(file, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new LibraryException("Impossibile leggere i dati", exception);
        }
    }

    private static String serializeBook(Book book) {
        return join(book.id(), book.title(), book.author(), book.isbn(), book.category());
    }

    private static Book deserializeBook(String line) {
        String[] parts = split(line, 5);
        return new Book(parts[0], parts[1], parts[2], parts[3], parts[4]);
    }

    private static String serializeUser(User user) {
        return join(user.id(), user.name(), user.email());
    }

    private static User deserializeUser(String line) {
        String[] parts = split(line, 3);
        return new User(parts[0], parts[1], parts[2]);
    }

    private static String serializeLoan(Loan loan) {
        return join(
                loan.id(),
                loan.bookId(),
                loan.userId(),
                loan.borrowedAt().toString(),
                loan.dueAt().toString(),
                loan.returnedAt() == null ? "" : loan.returnedAt().toString()
        );
    }

    private static Loan deserializeLoan(String line) {
        String[] parts = split(line, 6);
        Loan loan = new Loan(parts[0], parts[1], parts[2], LocalDate.parse(parts[3]), LocalDate.parse(parts[4]));
        if (!parts[5].isBlank()) {
            loan.markReturned(LocalDate.parse(parts[5]));
        }
        return loan;
    }

    private static String join(String... values) {
        List<String> escaped = new ArrayList<>(values.length);
        for (String value : values) {
            escaped.add(encode(value));
        }
        return String.join("|", escaped);
    }

    private static String[] split(String line, int expectedParts) {
        // Il limite -1 mantiene i token vuoti finali (importante per returnedAt vuoto)
        String[] rawParts = line.split("\\|", -1);
        if (rawParts.length != expectedParts) {
            throw new LibraryException("Dato corrotto nel file di storage");
        }
        String[] values = new String[expectedParts];
        for (int index = 0; index < expectedParts; index++) {
            values[index] = decode(rawParts[index]);
        }
        return values;
    }

    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value) {
        return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
    }
}