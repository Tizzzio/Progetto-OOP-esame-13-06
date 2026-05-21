package com.esameoop.library.repository;

import com.esameoop.library.domain.Loan;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface LoanRepository {

    void save(Loan loan);

    Optional<Loan> findById(String id);

    List<Loan> findAll();

    Optional<Loan> findOpenByBookId(String bookId);

    void replaceAll(Collection<Loan> loans);

    void clear();
}