package com.library.controller;

import com.library.entity.Author;
import com.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Spring MVC Controller for Author CRUD operations.
 * Handles HTTP requests and delegates to the service layer.
 */
@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Autowired
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /**
     * READ - List all authors
     */
    @GetMapping
    public String listAuthors(Model model) {
        List<Author> authors = authorService.getAllAuthors();
        model.addAttribute("authors", authors);
        model.addAttribute("pageTitle", "All Authors");
        return "authors/list";
    }

    /**
     * CREATE - Show add author form
     */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("pageTitle", "Add New Author");
        return "authors/form";
    }

    /**
     * CREATE - Handle form submission
     */
    @PostMapping("/save")
    public String saveAuthor(@Valid @ModelAttribute("author") Author author,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/form";
        }
        try {
            authorService.saveAuthor(author);
            redirectAttributes.addFlashAttribute("successMessage", "Author saved successfully!");
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMessage", "Error: " + e.getMessage());
            model.addAttribute("pageTitle", "Add New Author");
            return "authors/form";
        }
        return "redirect:/authors";
    }

    /**
     * UPDATE - Show edit form
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return authorService.getAuthorById(id)
                .map(author -> {
                    model.addAttribute("author", author);
                    model.addAttribute("pageTitle", "Edit Author");
                    return "authors/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Author not found!");
                    return "redirect:/authors";
                });
    }

    /**
     * UPDATE - Handle update form submission
     */
    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable Long id,
                               @Valid @ModelAttribute("author") Author author,
                               BindingResult bindingResult,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Author");
            return "authors/form";
        }
        try {
            authorService.updateAuthor(id, author);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating author: " + e.getMessage());
        }
        return "redirect:/authors";
    }

    /**
     * READ - View author details
     */
    @GetMapping("/{id}")
    public String viewAuthor(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return authorService.getAuthorById(id)
                .map(author -> {
                    model.addAttribute("author", author);
                    model.addAttribute("pageTitle", "Author Details");
                    return "authors/detail";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("errorMessage", "Author not found!");
                    return "redirect:/authors";
                });
    }
}
