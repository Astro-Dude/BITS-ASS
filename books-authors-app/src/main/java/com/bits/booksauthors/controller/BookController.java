package com.bits.booksauthors.controller;

import com.bits.booksauthors.entity.Book;
import com.bits.booksauthors.service.AuthorService;
import com.bits.booksauthors.service.BookService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("joinRows", bookService.findBookAuthorJoin());
        return "books/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        return "books/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("book") Book book,
                         BindingResult result,
                         @RequestParam(value = "authorId", required = false) Long authorId,
                         Model model,
                         RedirectAttributes ra) {
        if (result.hasErrors() || authorId == null) {
            if (authorId == null) {
                model.addAttribute("errorMessage", "Please select an author.");
            }
            model.addAttribute("authors", authorService.findAll());
            return "books/form";
        }
        try {
            bookService.save(book, authorId);
            ra.addFlashAttribute("successMessage", "Book '" + book.getTitle() + "' created.");
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMessage",
                    "Could not create book. ISBN must be unique. Details: "
                            + (ex.getMostSpecificCause() != null ? ex.getMostSpecificCause().getMessage() : ex.getMessage()));
        }
        return "redirect:/books";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findById(id));
        model.addAttribute("authors", authorService.findAll());
        return "books/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("book") Book book,
                         BindingResult result,
                         @RequestParam("authorId") Long authorId,
                         Model model,
                         RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            return "books/form";
        }
        try {
            bookService.update(id, book, authorId);
            ra.addFlashAttribute("successMessage", "Book updated.");
        } catch (DataIntegrityViolationException ex) {
            ra.addFlashAttribute("errorMessage",
                    "Update failed due to integrity violation: "
                            + (ex.getMostSpecificCause() != null ? ex.getMostSpecificCause().getMessage() : ex.getMessage()));
        }
        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        bookService.deleteById(id);
        ra.addFlashAttribute("successMessage", "Book deleted.");
        return "redirect:/books";
    }
}
