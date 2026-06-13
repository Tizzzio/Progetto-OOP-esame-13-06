package com.esameoop.library.domain;

import com.esameoop.library.exception.ValidationException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Nodo interno del Composite: mantiene figli e delega l'aggregazione
// di `getBooks()` ricorsivamente ai figli.
public final class CatalogCategory implements CatalogComponent {

    // Nome della categoria (invariabile dopo creazione)
    private final String name;
    // Lista mutabile dei figli; l'accesso esterno riceve una view non modificabile
    private final List<CatalogComponent> children = new ArrayList<>();

    public CatalogCategory(String name) {
        // Validazione minimale per mantenere l'invariante di dominio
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
        // Ricorsione: accumula i libri da tutti i figli (Composite pattern)
        List<Book> books = new ArrayList<>();
        for (CatalogComponent child : children) {
            books.addAll(child.getBooks());
        }
        return List.copyOf(books);
    }

    @Override
    public List<CatalogComponent> getChildren() {
        // Espone una view non modificabile per proteggere l'incapsulamento
        return Collections.unmodifiableList(children);
    }

    @Override
    public void add(CatalogComponent component) {
        // Operazione mutante: CatalogBook invece usa i default dell'interfaccia
        children.add(component);
    }

    @Override
    public void remove(CatalogComponent component) {
        // Rimuove un figlio; usato dalla UI o dai test
        children.remove(component);
    }

    public void clearChildren() {
        // Utility usata nei test per resettare la gerarchia
        children.clear();
    }
}