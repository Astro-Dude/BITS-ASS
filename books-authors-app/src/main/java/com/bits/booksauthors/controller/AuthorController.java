package com.bits.booksauthors.controller;

import com.bits.booksauthors.entity.Author;
import com.bits.booksauthors.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("authors", authorService.findAll());
        return "authors/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("author", new Author());
        return "authors/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("author") Author author,
                         BindingResult result,
                         RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "authors/form";
        }
        try {
            authorService.save(author);
            ra.addFlashAttribute("successMessage", "Author '" + author.getName() + "' created.");
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMessage",
                    "Could not create author. The name must be unique. Details: "
                            + (ex.getMostSpecificCause() != null ? ex.getMostSpecificCause().getMessage() : ex.getMessage()));
        }
        return "redirect:/authors";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("author", authorService.findById(id));
        return "authors/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("author") Author author,
                         BindingResult result,
                         RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "authors/form";
        }
        try {
            authorService.update(id, author);
            ra.addFlashAttribute("successMessage", "Author updated.");
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMessage", "Update failed due to integrity violation: " + ex.getMostSpecificCause().getMessage());
        }
        return "redirect:/authors";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            authorService.deleteById(id);
            ra.addFlashAttribute("successMessage", "Author deleted.");
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMessage",
                    "Cannot delete author because books are still linked to them.");
        }
        return "redirect:/authors";
    }
}
