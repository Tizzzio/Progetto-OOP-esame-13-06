package com.esameoop.library.service;

import com.esameoop.library.domain.Book;
import com.esameoop.library.domain.CatalogCategory;
import com.esameoop.library.domain.CatalogComponent;
import com.esameoop.library.domain.Loan;
import com.esameoop.library.domain.User;
import com.esameoop.library.exception.BusinessRuleException;
import com.esameoop.library.exception.LibraryException;
import com.esameoop.library.exception.NotFoundException;
import com.esameoop.library.exception.ValidationException;
import com.esameoop.library.factory.LibraryFactory;
import com.esameoop.library.persistence.FileLibraryStorage;
import com.esameoop.library.repository.BookRepository;
import com.esameoop.library.repository.LoanRepository;
import com.esameoop.library.repository.UserRepository;
import com.esameoop.library.strategy.BookSearchStrategy;
import com.esameoop.library.strategy.BookSortStrategy;
import com.esameoop.library.strategy.KeywordBookSearchStrategy;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Service di dominio: orchestration tra repository, factory e storage.
// Riceve dipendenze via constructor injection per testabilità (DI esplicita).
public final class LibraryService {

    private static final int STANDARD_LOAN_DAYS = 30;

    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final LoanRepository loanRepository;
    private final LibraryFactory factory;
    private final FileLibraryStorage storage;
    private final CatalogCategory rootCatalog;
    // LinkedHashMap mantiene l'ordine di inserimento per un output prevedibile
    private final Map<String, CatalogCategory> categoriesByPath = new LinkedHashMap<>();

    public LibraryService(BookRepository bookRepository,
                          UserRepository userRepository,
                          LoanRepository loanRepository,
                          LibraryFactory factory,
                          FileLibraryStorage storage) {
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
        this.loanRepository = loanRepository;
        this.factory = factory;
        this.storage = storage;
        this.rootCatalog = factory.createCategory("Library");
        categoriesByPath.put("", rootCatalog);
        loadState();
    }

    public Book addBook(String title, String author, String isbn, String categoryPath) {
        String normalizedIsbn = requireText(isbn, "isbn");
        if (bookRepository.findByIsbn(normalizedIsbn).isPresent()) {
            throw new BusinessRuleException("ISBN già presente");
        }
        Book book = factory.createBook(title, author, normalizedIsbn, categoryPath);
        bookRepository.save(book);
        attachBook(book);
        persist();
        return book;
    }

    public User registerUser(String name, String email) {
        User user = factory.createUser(name, email);
        userRepository.save(user);
        persist();
        return user;
    }

    public Loan borrowBook(String bookId, String userId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new NotFoundException("Libro non trovato"));
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("Utente non trovato"));
        if (loanRepository.findOpenByBookId(book.id()).isPresent()) {
            throw new BusinessRuleException("Libro già in prestito");
        }
        Loan loan = factory.createLoan(book, user, STANDARD_LOAN_DAYS);
        loanRepository.save(loan);
        persist();
        return loan;
    }

    public Loan returnBook(String loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new NotFoundException("Prestito non trovato"));
        loan.markReturned(LocalDate.now());
        persist();
        return loan;
    }

    public CatalogComponent getCatalog() {
        return rootCatalog;
    }

    public List<Book> searchBooks(String keyword) {
        return searchBooks(new KeywordBookSearchStrategy(keyword));
    }

    public List<Book> searchBooks(BookSearchStrategy strategy) {
        return bookRepository.findAll().stream()
                .filter(strategy::matches)
                .toList();
    }

    public List<Book> listBooks() {
        return bookRepository.findAll();
    }

    /**
     * Ordina i libri secondo la strategia fornita.
     * @param strategy la strategia di ordinamento
     * @return lista ordinata di libri
     */
    public List<Book> sortBooks(BookSortStrategy strategy) {
        return strategy.sort(bookRepository.findAll());
    }

    public void saveState() {
        persist();
    }

    private void attachBook(Book book) {
        CatalogCategory category = ensureCategoryPath(book.category());
        category.add(factory.createBookNode(book));
    }

    private CatalogCategory ensureCategoryPath(String categoryPath) {
        String normalized = categoryPath == null ? "" : categoryPath.trim();
        if (normalized.isEmpty()) {
            return rootCatalog;
        }

        String[] segments = normalized.split("/");
        StringBuilder pathBuilder = new StringBuilder();
        CatalogCategory current = rootCatalog;
        for (String segment : segments) {
            String trimmed = segment.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            if (pathBuilder.length() > 0) {
                pathBuilder.append('/');
            }
            pathBuilder.append(trimmed);
            String key = pathBuilder.toString();
            CatalogCategory next = categoriesByPath.get(key);
            if (next == null) {
                next = factory.createCategory(trimmed);
                categoriesByPath.put(key, next);
                current.add(next);
            }
            current = next;
        }
        return current;
    }

    private void loadState() {
        try {
            bookRepository.replaceAll(storage.loadBooks());
            userRepository.replaceAll(storage.loadUsers());
            loanRepository.replaceAll(storage.loadLoans());
            rebuildCatalog();
        } catch (LibraryException exception) {
            throw exception;
        } catch (RuntimeException exception) {
            throw new LibraryException("Errore nel caricamento dei dati", exception);
        }
    }

    private void rebuildCatalog() {
        rootCatalog.clearChildren();
        categoriesByPath.clear();
        categoriesByPath.put("", rootCatalog);
        for (Book book : bookRepository.findAll()) {
            attachBook(book);
        }
    }

    private void persist() {
        storage.saveBooks(bookRepository.findAll());
        storage.saveUsers(userRepository.findAll());
        storage.saveLoans(loanRepository.findAll());
    }

    private static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException("Campo obbligatorio mancante: " + field);
        }
        return value.trim();
    }
}