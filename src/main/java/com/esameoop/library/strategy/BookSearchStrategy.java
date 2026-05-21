package com.esameoop.library.strategy;

import com.esameoop.library.domain.Book;

public interface BookSearchStrategy {

    boolean matches(Book book);
}