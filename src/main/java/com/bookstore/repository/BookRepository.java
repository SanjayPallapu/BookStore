package com.bookstore.repository;

import com.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Custom query: INNER JOIN between Book and Author tables.
     * Returns all books along with their author information.
     */
    @Query("SELECT b FROM Book b INNER JOIN b.author a")
    List<Book> findBooksWithAuthors();
}
