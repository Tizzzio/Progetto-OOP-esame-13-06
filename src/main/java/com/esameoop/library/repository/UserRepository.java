package com.esameoop.library.repository;

import com.esameoop.library.domain.User;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface UserRepository {

    void save(User user);

    Optional<User> findById(String id);

    List<User> findAll();

    void replaceAll(Collection<User> users);

    void clear();
}