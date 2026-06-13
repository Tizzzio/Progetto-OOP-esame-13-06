package com.esameoop.library.repository;

import com.esameoop.library.domain.Loan;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Repository per i prestiti (Loan).
 *
 * Contiene un metodo utility `findOpenByBookId` che restituisce il prestito attivo
 * per un libro (se presente). Questa logica potrebbe anche essere implementata con
 * query in una persistenza relazionale, ma qui è sufficiente filtrare in memoria.
 */
public interface LoanRepository {

    void save(Loan loan);

    Optional<Loan> findById(String id);

    List<Loan> findAll();

    /**
     * Ritorna il prestito aperto (isOpen()) per il bookId, se esiste.
     */
    Optional<Loan> findOpenByBookId(String bookId);

    void replaceAll(Collection<Loan> loans);

    void clear();
}