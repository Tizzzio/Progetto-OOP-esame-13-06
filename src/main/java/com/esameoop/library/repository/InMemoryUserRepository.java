package com.esameoop.library.repository;

import com.esameoop.library.domain.User;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Repository in-memory per User; semplice e test-friendly.
public final class InMemoryUserRepository implements UserRepository {

    // LinkedHashMap per mantenere ordine di inserimento
    private final Map<String, User> usersById = new LinkedHashMap<>();

    @Override
    public void save(User user) {
        usersById.put(user.id(), user);
    }

    @Override
    public Optional<User> findById(String id) {
        return Optional.ofNullable(usersById.get(id));
    }

    @Override
    public List<User> findAll() {
        return List.copyOf(usersById.values());
    }

    @Override
    public void replaceAll(Collection<User> users) {
        usersById.clear();
        for (User user : users) {
            usersById.put(user.id(), user);
        }
    }

    @Override
    public void clear() {
        usersById.clear();
    }
}