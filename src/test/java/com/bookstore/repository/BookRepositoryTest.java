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
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author testAuthor;
    private Book testBook;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        testAuthor = authorRepository.save(new Author("Test Author", "test@example.com", "American"));
        testBook = bookRepository.save(new Book("Test Book", "978-1234567890", 19.99, 2023, testAuthor));
    }

    @Test
    void testSaveBook() {
        Book saved = bookRepository.save(new Book("New Book", "978-0000000002", 14.99, 2022, testAuthor));
        assertNotNull(saved.getId());
        assertEquals("New Book", saved.getTitle());
    }

    @Test
    void testFindAll() {
        bookRepository.save(new Book("Another Book", "978-0000000003", 11.99, 2021, testAuthor));
        List<Book> books = bookRepository.findAll();
        assertTrue(books.size() >= 2);
    }

    @Test
    void testFindById() {
        assertTrue(bookRepository.findById(testBook.getId()).isPresent());
        assertEquals("Test Book", bookRepository.findById(testBook.getId()).get().getTitle());
    }

    @Test
    void testFindBooksWithAuthors() {
        List<Book> booksWithAuthors = bookRepository.findBooksWithAuthors();
        assertFalse(booksWithAuthors.isEmpty());
        assertNotNull(booksWithAuthors.get(0).getAuthor());
        assertEquals("Test Author", booksWithAuthors.get(0).getAuthor().getName());
    }

    @Test
    void testUpdateBook() {
        testBook.setTitle("Updated Title");
        testBook.setPrice(24.99);
        Book updated = bookRepository.save(testBook);
        assertEquals("Updated Title", updated.getTitle());
        assertEquals(24.99, updated.getPrice());
    }
}
