
package com.libratrack.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import com.libratrack.model.Book;

class CsvBookRepositoryTest {

    @TempDir
    Path tempDir;

    private CsvBookRepository repository;
    private Path csvFile;

    @BeforeEach
    void setUp() {
        csvFile = tempDir.resolve("books.csv");
        repository = new CsvBookRepository(csvFile);
    }

    private Book createBook(String id, String title) {
        return new Book(
                id,
                title,
                "Test Author",
                "ISBN-" + id,
                "Computer Science"
        );
    }

    @Test
    void testAddBook() {
        Book book = createBook("B001", "Java Programming");

        repository.addBook(book);

        assertEquals(1, repository.getAllBooks().size());
        assertTrue(repository.findBookById("B001").isPresent());
    }

    @Test
    void testFindBookById() {
        repository.addBook(createBook("B002", "Software Engineering"));

        assertTrue(repository.findBookById("B002").isPresent());
        assertFalse(repository.findBookById("B999").isPresent());
    }

    @Test
    void testGetAllBooks() {
        repository.addBook(createBook("B001", "Java"));
        repository.addBook(createBook("B002", "Python"));

        assertEquals(2, repository.getAllBooks().size());
    }

    @Test
    void testGetAllBooksReturnsSeparateList() {
        repository.addBook(createBook("B001", "Java"));

        var books = repository.getAllBooks();
        books.clear();

        assertEquals(1, repository.getAllBooks().size());
    }

    @Test
    void testUpdateBook() {
        repository.addBook(createBook("B001", "Old Title"));

        Book updatedBook = createBook("B001", "Updated Title");
        repository.updateBook(updatedBook);

        assertEquals(
                "Updated Title",
                repository.findBookById("B001").orElseThrow().getTitle()
        );
    }

    @Test
    void testDeleteBook() {
        repository.addBook(createBook("B001", "Java"));

        repository.deleteBook("B001");

        assertTrue(repository.getAllBooks().isEmpty());
        assertFalse(repository.findBookById("B001").isPresent());
    }

    @Test
    void testBookPersistenceAfterReload() {
        repository.addBook(createBook("B001", "Java Programming"));

        CsvBookRepository newRepository =
                new CsvBookRepository(csvFile);

        assertEquals(1, newRepository.getAllBooks().size());
        assertEquals(
                "Java Programming",
                newRepository.findBookById("B001")
                        .orElseThrow().getTitle()
        );
    }

    @Test
    void testCsvHandlesCommasAndQuotes() {
        Book book = createBook("B001", "Java, \"Advanced\" Programming");

        repository.addBook(book);

        CsvBookRepository newRepository =
                new CsvBookRepository(csvFile);

        assertEquals(
                "Java, \"Advanced\" Programming",
                newRepository.findBookById("B001")
                        .orElseThrow().getTitle()
        );
    }
}
