package com.bookstore.controller;

import com.bookstore.entity.Author;
import com.bookstore.service.AuthorService;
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
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /** READ: List all authors */
    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorService.findAll();
        model.addAttribute("authors", authors);
        return "author-list";
    }

    /** CREATE: Show add author form */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("pageTitle", "Add New Author");
        return "author-form";
    }

    /** CREATE: Handle form submission */
    @PostMapping("/save")
    public String saveAuthor(@Valid @ModelAttribute("author") Author author,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", author.getId() == null ? "Add New Author" : "Edit Author");
            return "author-form";
        }
        try {
            authorService.save(author);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Author '" + author.getName() + "' saved successfully!");
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage",
                    "Error: An author with this email already exists. Please use a unique email.");
            model.addAttribute("pageTitle", author.getId() == null ? "Add New Author" : "Edit Author");
            return "author-form";
        }
        return "redirect:/authors";
    }

    /** UPDATE: Show edit form */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return authorService.findById(id)
                .map(author -> {
                    model.addAttribute("author", author);
                    model.addAttribute("pageTitle", "Edit Author");
                    return "author-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Author not found with ID: " + id);
                    return "redirect:/authors";
                });
    }

    /** READ: Custom inner join - Authors with Books */
    @GetMapping("/with-books")
    public String authorsWithBooks(Model model) {
        List<Author> authors = authorService.findAuthorsWithBooks();
        model.addAttribute("authors", authors);
        model.addAttribute("pageTitle", "Authors with Books (Inner Join)");
        return "author-join-results";
    }
}
