package com.libratrack.repository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.libratrack.model.Book;

public class CsvBookRepository implements BookRepository {

    private static final int CSV_FIELD_COUNT = 6;

    private final List<Book> books = new ArrayList<>();
    private final Path filePath;

    public CsvBookRepository() {
        this(Paths.get("data", "books.csv"));
    }

    // Constructor for isolated testing
    public CsvBookRepository(Path filePath) {
        this.filePath = filePath;
        loadBooks();
    }

    @Override
    public void addBook(Book book) {
        books.add(book);
        saveBooks();
    }

    @Override
    public Optional<Book> findBookById(String bookId) {
        return books.stream()
                .filter(book -> book.getBookId().equals(bookId))
                .findFirst();
    }

    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    @Override
    public void updateBook(Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getBookId()
                    .equals(updatedBook.getBookId())) {
                books.set(i, updatedBook);
                saveBooks();
                return;
            }
        }
    }

    @Override
    public void deleteBook(String bookId) {
        books.removeIf(book -> book.getBookId().equals(bookId));
        saveBooks();
    }

    private void saveBooks() {
        try {
            Files.createDirectories(filePath.getParent());

            List<String> lines = new ArrayList<>();

            for (Book book : books) {
                lines.add(
                        csv(book.getBookId()) + ","
                        + csv(book.getTitle()) + ","
                        + csv(book.getAuthor()) + ","
                        + csv(book.getIsbn()) + ","
                        + csv(book.getCategory()) + ","
                        + book.isAvailable()
                );
            }

            Files.write(filePath, lines, StandardCharsets.UTF_8);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to save books CSV file.", e);
        }
    }

    private void loadBooks() {
        if (!Files.exists(filePath)) {
            return;
        }

        try {
            for (String line : Files.readAllLines(
                    filePath, StandardCharsets.UTF_8)) {

                String[] data = line.split(
                        ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                if (data.length != CSV_FIELD_COUNT) {
                    continue;
                }

                Book book = new Book(
                        uncsv(data[0]),
                        uncsv(data[1]),
                        uncsv(data[2]),
                        uncsv(data[3]),
                        uncsv(data[4])
                );

                book.setAvailable(Boolean.parseBoolean(data[5]));
                books.add(book);
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to load books CSV file.", e);
        }
    }

    private String csv(String value) {
        String safeValue = value == null ? "" : value;
        return "\"" + safeValue.replace("\"", "\"\"") + "\"";
    }

    private String uncsv(String value) {
        if (value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1)
                    .replace("\"\"", "\"");
        }
        return value;
    }
}
