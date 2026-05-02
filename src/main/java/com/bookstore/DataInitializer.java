package com.bookstore;

import com.bookstore.entity.Author;
import com.bookstore.entity.Book;
import com.bookstore.repository.AuthorRepository;
import com.bookstore.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public DataInitializer(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        // Create 10 Authors
        Author a1 = authorRepository.save(new Author("George Orwell", "orwell@books.com", "British"));
        Author a2 = authorRepository.save(new Author("Jane Austen", "austen@books.com", "British"));
        Author a3 = authorRepository.save(new Author("Mark Twain", "twain@books.com", "American"));
        Author a4 = authorRepository.save(new Author("Leo Tolstoy", "tolstoy@books.com", "Russian"));
        Author a5 = authorRepository.save(new Author("Gabriel Garcia Marquez", "marquez@books.com", "Colombian"));
        Author a6 = authorRepository.save(new Author("Haruki Murakami", "murakami@books.com", "Japanese"));
        Author a7 = authorRepository.save(new Author("Chinua Achebe", "achebe@books.com", "Nigerian"));
        Author a8 = authorRepository.save(new Author("Fyodor Dostoevsky", "dostoevsky@books.com", "Russian"));
        Author a9 = authorRepository.save(new Author("Virginia Woolf", "woolf@books.com", "British"));
        Author a10 = authorRepository.save(new Author("Ernest Hemingway", "hemingway@books.com", "American"));

        // Create 10 Books
        bookRepository.save(new Book("1984", "978-0451524935", 9.99, 1949, a1));
        bookRepository.save(new Book("Animal Farm", "978-0451526342", 7.99, 1945, a1));
        bookRepository.save(new Book("Pride and Prejudice", "978-0141439518", 6.99, 1813, a2));
        bookRepository.save(new Book("Adventures of Huckleberry Finn", "978-0486280615", 5.99, 1884, a3));
        bookRepository.save(new Book("War and Peace", "978-0199232765", 12.99, 1869, a4));
        bookRepository.save(new Book("One Hundred Years of Solitude", "978-0060883287", 14.99, 1967, a5));
        bookRepository.save(new Book("Norwegian Wood", "978-0375704024", 11.99, 1987, a6));
        bookRepository.save(new Book("Things Fall Apart", "978-0385474542", 10.99, 1958, a7));
        bookRepository.save(new Book("Crime and Punishment", "978-0486415871", 8.99, 1866, a8));
        bookRepository.save(new Book("Mrs Dalloway", "978-0156628709", 9.49, 1925, a9));

        System.out.println("=== Database initialized with 10 Authors and 10 Books ===");
    }
}
