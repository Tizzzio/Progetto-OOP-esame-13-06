package com.esameoop.library;

import com.esameoop.library.exception.LibraryException;
import com.esameoop.library.domain.Book;
import com.esameoop.library.factory.LibraryFactory;
import com.esameoop.library.iterator.CatalogIterator;
import com.esameoop.library.persistence.FileLibraryStorage;
import com.esameoop.library.repository.InMemoryBookRepository;
import com.esameoop.library.repository.InMemoryLoanRepository;
import com.esameoop.library.repository.InMemoryUserRepository;
import com.esameoop.library.service.LibraryService;
import com.esameoop.library.strategy.ByTitleSortStrategy;
import com.esameoop.library.strategy.ByAuthorSortStrategy;
import com.esameoop.library.strategy.ByIsbnSortStrategy;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class LibraryApplication {

    private static final Logger LOGGER = Logger.getLogger(LibraryApplication.class.getName());

    private LibraryApplication() {
    }

    public static void main(String[] args) {
        // Entry point CLI: usa `data/` come working directory per i file di storage.
        // Nota: se si esegue il JAR da un'altra cartella, assicurarsi che `data/` esista.
        var storage = new FileLibraryStorage(Path.of("data"));
        var service = new LibraryService(
                new InMemoryBookRepository(),
                new InMemoryUserRepository(),
                new InMemoryLoanRepository(),
                new LibraryFactory(),
                storage
        );

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                try {
                    running = handleChoice(choice, scanner, service);
                } catch (LibraryException exception) {
                    System.out.println("Errore: " + exception.getMessage());
                    LOGGER.log(Level.WARNING, exception.getMessage(), exception);
                }
            }
            service.saveState();
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1) Aggiungi libro");
        System.out.println("2) Registra utente");
        System.out.println("3) Presta libro");
        System.out.println("4) Restituisci libro");
        System.out.println("5) Elenca catalogo");
        System.out.println("6) Cerca libri");
        System.out.println("7) Elenca tutti i libri");
        System.out.println("8) Ordina libri");
        System.out.println("9) Salva ed esci");
        System.out.print("Scelta: ");
    }

    private static boolean handleChoice(String choice, Scanner scanner, LibraryService service) {
        return switch (choice) {
            case "1" -> {
                System.out.print("Titolo: ");
                String title = scanner.nextLine();
                System.out.print("Autore: ");
                String author = scanner.nextLine();
                System.out.print("ISBN: ");
                String isbn = scanner.nextLine();
                System.out.print("Categoria: ");
                String category = scanner.nextLine();
                System.out.println("Creato: " + service.addBook(title, author, isbn, category));
                yield true;
            }
            case "2" -> {
                System.out.print("Nome: ");
                String name = scanner.nextLine();
                System.out.print("Email: ");
                String email = scanner.nextLine();
                System.out.println("Creato: " + service.registerUser(name, email));
                yield true;
            }
            case "3" -> {
                System.out.print("ID libro: ");
                String bookId = scanner.nextLine();
                System.out.print("ID utente: ");
                String userId = scanner.nextLine();
                System.out.println("Prestito: " + service.borrowBook(bookId, userId));
                yield true;
            }
            case "4" -> {
                System.out.print("ID prestito: ");
                String loanId = scanner.nextLine();
                System.out.println("Restituito: " + service.returnBook(loanId));
                yield true;
            }
            case "5" -> {
                var iterator = new CatalogIterator(service.getCatalog());
                while (iterator.hasNext()) {
                    System.out.println(iterator.next().displayLabel());
                }
                yield true;
            }
            case "6" -> {
                System.out.print("Keyword di ricerca: ");
                String keyword = scanner.nextLine();
                List<Book> results = service.searchBooks(keyword);
                results.forEach(book -> System.out.println(book.displayLabel()));
                yield true;
            }
            case "7" -> {
                List<Book> books = service.listBooks();
                books.forEach(book -> System.out.println(book.displayLabel()));
                yield true;
            }
            case "8" -> {
                System.out.println();
                System.out.println("Ordinamento per:");
                System.out.println("1) Titolo");
                System.out.println("2) Autore");
                System.out.println("3) ISBN");
                System.out.print("Scelta: ");
                String sortChoice = scanner.nextLine().trim();
                List<Book> sorted = switch (sortChoice) {
                    case "1" -> service.sortBooks(new ByTitleSortStrategy());
                    case "2" -> service.sortBooks(new ByAuthorSortStrategy());
                    case "3" -> service.sortBooks(new ByIsbnSortStrategy());
                    default -> {
                        System.out.println("Scelta non valida.");
                        yield service.listBooks();
                    }
                };
                sorted.forEach(book -> System.out.println(book.displayLabel()));
                yield true;
            }
            case "9" -> false;
            default -> {
                System.out.println("Scelta non valida.");
                yield true;
            }
        };
    }
}