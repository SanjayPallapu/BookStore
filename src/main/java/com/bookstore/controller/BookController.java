package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.service.AuthorService;
import com.bookstore.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    @Autowired
    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    /** READ: List all books */
    @GetMapping
    public String listBooks(Model model) {
        List<Book> books = bookService.findAll();
        model.addAttribute("books", books);
        return "book-list";
    }

    /** CREATE: Show add book form */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("pageTitle", "Add New Book");
        return "book-form";
    }

    /** CREATE: Handle form submission */
    @PostMapping("/save")
    public String saveBook(@Valid @ModelAttribute("book") Book book,
                           BindingResult result,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("pageTitle", book.getId() == null ? "Add New Book" : "Edit Book");
            return "book-form";
        }
        try {
            bookService.save(book);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Book '" + book.getTitle() + "' saved successfully!");
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage",
                    "Error: A book with this ISBN already exists. Please use a unique ISBN.");
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("pageTitle", book.getId() == null ? "Add New Book" : "Edit Book");
            return "book-form";
        }
        return "redirect:/books";
    }

    /** UPDATE: Show edit form */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return bookService.findById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    model.addAttribute("authors", authorService.findAll());
                    model.addAttribute("pageTitle", "Edit Book");
                    return "book-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Book not found with ID: " + id);
                    return "redirect:/books";
                });
    }

    /** READ: Custom inner join - Books with Authors */
    @GetMapping("/with-authors")
    public String booksWithAuthors(Model model) {
        List<Book> books = bookService.findBooksWithAuthors();
        model.addAttribute("books", books);
        model.addAttribute("pageTitle", "Books with Authors (Inner Join)");
        return "book-join-results";
    }
}
