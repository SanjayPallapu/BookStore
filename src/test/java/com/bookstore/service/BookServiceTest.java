package com.bookstore.service;

import com.bookstore.entity.Author;
import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book testBook;
    private Author testAuthor;

    @BeforeEach
    void setUp() {
        testAuthor = new Author("Test Author", "test@example.com", "American");
        testAuthor.setId(1L);
        testBook = new Book("Test Book", "978-1234567890", 19.99, 2023, testAuthor);
        testBook.setId(1L);
    }

    @Test
    void testFindAll() {
        Book book2 = new Book("Book 2", "978-0000000002", 14.99, 2022, testAuthor);
        book2.setId(2L);
        when(bookRepository.findAll()).thenReturn(Arrays.asList(testBook, book2));

        List<Book> result = bookService.findAll();
        assertEquals(2, result.size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));

        Optional<Book> result = bookService.findById(1L);
        assertTrue(result.isPresent());
        assertEquals("Test Book", result.get().getTitle());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testFindByIdNotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Book> result = bookService.findById(99L);
        assertFalse(result.isPresent());
        verify(bookRepository, times(1)).findById(99L);
    }

    @Test
    void testSave() {
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);

        Book saved = bookService.save(testBook);
        assertNotNull(saved);
        assertEquals("Test Book", saved.getTitle());
        assertEquals(19.99, saved.getPrice());
        verify(bookRepository, times(1)).save(testBook);
    }

    @Test
    void testFindBooksWithAuthors() {
        when(bookRepository.findBooksWithAuthors()).thenReturn(Arrays.asList(testBook));

        List<Book> result = bookService.findBooksWithAuthors();
        assertEquals(1, result.size());
        assertNotNull(result.get(0).getAuthor());
        verify(bookRepository, times(1)).findBooksWithAuthors();
    }
}
