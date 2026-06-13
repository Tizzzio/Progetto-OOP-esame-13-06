package com.esameoop.library.repository;

import com.esameoop.library.domain.Loan;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Repository in-memory per Loan: ricerca `findOpenByBookId` filtra su `isOpen()`
// Alternativa: query diretta su DB se la persistenza diventasse relazionale.
public final class InMemoryLoanRepository implements LoanRepository {

    // Mantiene ordine inserimento; sufficiente per demo/test
    private final Map<String, Loan> loansById = new LinkedHashMap<>();

    @Override
    public void save(Loan loan) {
        loansById.put(loan.id(), loan);
    }

    @Override
    public Optional<Loan> findById(String id) {
        return Optional.ofNullable(loansById.get(id));
    }

    @Override
    public List<Loan> findAll() {
        return List.copyOf(loansById.values());
    }

    @Override
    public Optional<Loan> findOpenByBookId(String bookId) {
        return loansById.values().stream()
                .filter(loan -> loan.bookId().equals(bookId) && loan.isOpen())
                .findFirst();
    }

    @Override
    public void replaceAll(Collection<Loan> loans) {
        loansById.clear();
        for (Loan loan : loans) {
            loansById.put(loan.id(), loan);
        }
    }

    @Override
    public void clear() {
        loansById.clear();
    }
}