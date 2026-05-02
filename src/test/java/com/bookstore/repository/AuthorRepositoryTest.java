package com.bookstore.repository;

import com.bookstore.entity.Author;
import com.bookstore.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author testAuthor;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        testAuthor = authorRepository.save(new Author("Test Author", "test@example.com", "American"));
    }

    @Test
    void testSaveAuthor() {
        Author saved = authorRepository.save(new Author("New Author", "new@example.com", "British"));
        assertNotNull(saved.getId());
        assertEquals("New Author", saved.getName());
    }

    @Test
    void testFindAll() {
        authorRepository.save(new Author("Author 2", "author2@example.com", "French"));
        List<Author> authors = authorRepository.findAll();
        assertTrue(authors.size() >= 2);
    }

    @Test
    void testFindById() {
        assertTrue(authorRepository.findById(testAuthor.getId()).isPresent());
        assertEquals("Test Author", authorRepository.findById(testAuthor.getId()).get().getName());
    }

    @Test
    void testFindAuthorsWithBooks() {
        // Author without books should NOT appear
        List<Author> authorsWithBooks = authorRepository.findAuthorsWithBooks();
        assertTrue(authorsWithBooks.isEmpty());

        // Add a book to the author
        bookRepository.save(new Book("Test Book", "978-0000000001", 9.99, 2023, testAuthor));

        // Now author should appear
        authorsWithBooks = authorRepository.findAuthorsWithBooks();
        assertEquals(1, authorsWithBooks.size());
        assertEquals("Test Author", authorsWithBooks.get(0).getName());
    }

    @Test
    void testUpdateAuthor() {
        testAuthor.setName("Updated Name");
        Author updated = authorRepository.save(testAuthor);
        assertEquals("Updated Name", updated.getName());
    }
}
