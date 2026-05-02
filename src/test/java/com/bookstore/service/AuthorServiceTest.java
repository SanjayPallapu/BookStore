package com.bookstore.service;

import com.bookstore.entity.Author;
import com.bookstore.repository.AuthorRepository;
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
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author testAuthor;

    @BeforeEach
    void setUp() {
        testAuthor = new Author("Test Author", "test@example.com", "American");
        testAuthor.setId(1L);
    }

    @Test
    void testFindAll() {
        Author author2 = new Author("Author 2", "author2@example.com", "British");
        author2.setId(2L);
        when(authorRepository.findAll()).thenReturn(Arrays.asList(testAuthor, author2));

        List<Author> result = authorService.findAll();
        assertEquals(2, result.size());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(testAuthor));

        Optional<Author> result = authorService.findById(1L);
        assertTrue(result.isPresent());
        assertEquals("Test Author", result.get().getName());
        verify(authorRepository, times(1)).findById(1L);
    }

    @Test
    void testFindByIdNotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Author> result = authorService.findById(99L);
        assertFalse(result.isPresent());
        verify(authorRepository, times(1)).findById(99L);
    }

    @Test
    void testSave() {
        when(authorRepository.save(any(Author.class))).thenReturn(testAuthor);

        Author saved = authorService.save(testAuthor);
        assertNotNull(saved);
        assertEquals("Test Author", saved.getName());
        verify(authorRepository, times(1)).save(testAuthor);
    }

    @Test
    void testFindAuthorsWithBooks() {
        when(authorRepository.findAuthorsWithBooks()).thenReturn(Arrays.asList(testAuthor));

        List<Author> result = authorService.findAuthorsWithBooks();
        assertEquals(1, result.size());
        verify(authorRepository, times(1)).findAuthorsWithBooks();
    }
}
