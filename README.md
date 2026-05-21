# Library Management - OOP Exam Project

Prima base del progetto di gestione biblioteca in Java.

## Overview

Applicazione console per gestire una piccola biblioteca. Il dominio è separato dalla UI e i pattern richiesti sono usati in modo concreto:

- **Factory** per creare libri, utenti, prestiti e nodi del catalogo
- **Composite** per rappresentare il catalogo come albero di categorie e libri
- **Iterator** per navigare il catalogo in profondità
- **Exception Shielding** per mostrare messaggi controllati e non stack trace alla console
- **Strategy** per la ricerca libri tramite keyword

## Architettura

```mermaid
classDiagram
	class LibraryApplication
	class LibraryService
	class LibraryFactory
	class FileLibraryStorage
	class BookRepository
	class UserRepository
	class LoanRepository
	class CatalogComponent
	class CatalogCategory
	class CatalogBook
	class BookSearchStrategy
	class KeywordBookSearchStrategy

	LibraryApplication --> LibraryService
	LibraryService --> LibraryFactory
	LibraryService --> FileLibraryStorage
	LibraryService --> BookRepository
	LibraryService --> UserRepository
	LibraryService --> LoanRepository
	CatalogCategory ..|> CatalogComponent
	CatalogBook ..|> CatalogComponent
	KeywordBookSearchStrategy ..|> BookSearchStrategy
```

```mermaid
flowchart LR
	UI[Console UI] --> S[Application Service]
	S --> R[Repositories]
	S --> P[File Persistence]
	S --> D[Domain Model]
```

## Diagrammi e Screenshots

### Diagrammi Draw.io

Per una visione più completa dell'architettura, consulta il file `Diagramma-OOP.drawio`:

- Apri il file con [draw.io](https://draw.io) online
- Oppure con l'app desktop di draw.io
- O nel browser direttamente dal repo

Il diagramma illustra:

- Dipendenze tra componenti
- Flusso di dati
- Pattern OOP implementati
- Struttura layer applicativo

![](screenshots/Screenshot%202026-05-21%20095036.png)

![](screenshots/Screenshot%202026-05-21%20095057.png)

![](screenshots/Screenshot%202026-05-21%20095152.png)

![](screenshots/Screenshot%202026-05-21%20095206.png)

![](screenshots/Screenshot%202026-05-21%20095216.png)

## Scelte iniziali

- **Dominio**: biblioteca
- **Interfaccia**: console CLI
- **Build tool**: Maven
- **Java target**: 17 LTS

## Struttura attuale

- `domain`: entità e Composite del catalogo
- `factory`: creazione centralizzata degli oggetti
- `iterator`: attraversamento del catalogo
- `repository`: storage in memoria
- `persistence`: salvataggio/caricamento su file di testo
- `service`: logica applicativa e regole di business
- `LibraryApplication`: console di partenza

## Funzionalità già presenti

- aggiunta libri
- registrazione utenti
- prestito libro
- restituzione libro
- navigazione catalogo con Iterator
- ricerca libri con Strategy
- persistenza base su file (`data/books.txt`, `data/users.txt`, `data/loans.txt`)
- test JUnit iniziali

## Come eseguire

Serve un ambiente con:

- Java 17
- Maven

Poi eseguire:

```bash
mvn test
mvn exec:java
```

Se vuoi avviare direttamente l'applicazione da IDE, la classe principale è `com.esameoop.library.LibraryApplication`.
