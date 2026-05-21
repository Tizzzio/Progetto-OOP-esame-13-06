package com.esameoop.library.domain;

import com.esameoop.library.exception.ValidationException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CatalogCategory implements CatalogComponent {

    private final String name;
    private final List<CatalogComponent> children = new ArrayList<>();

    public CatalogCategory(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Nome categoria obbligatorio");
        }
        this.name = name.trim();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public List<Book> getBooks() {
        List<Book> books = new ArrayList<>();
        for (CatalogComponent child : children) {
            books.addAll(child.getBooks());
        }
        return List.copyOf(books);
    }

    @Override
    public List<CatalogComponent> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public void add(CatalogComponent component) {
        children.add(component);
    }

    @Override
    public void remove(CatalogComponent component) {
        children.remove(component);
    }

    public void clearChildren() {
        children.clear();
    }
}