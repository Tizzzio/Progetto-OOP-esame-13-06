package com.esameoop.library.repository;

import com.esameoop.library.domain.User;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

/**
 * Repository per gli utenti. API minimale per le operazioni necessarie al servizio.
 *
 * Ritorna `Optional` per trovare utenti in modo sicuro. `replaceAll` è utilizzato
 * al caricamento dei dati dalla persistenza e `clear` nei test.
 */
public interface UserRepository {

    void save(User user);

    Optional<User> findById(String id);

    List<User> findAll();

    void replaceAll(Collection<User> users);

    void clear();
}