package com.dbasgn.controller;

import com.dbasgn.entity.Book;
import com.dbasgn.service.AuthorService;
import com.dbasgn.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
        return "books/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("authors", authorService.findAll());
        return "books/form";
    }

    @PostMapping
    public String create(@RequestParam String title,
                         @RequestParam String isbn,
                         @RequestParam String price,
                         @RequestParam Long authorId,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        try {
            bookService.create(title, isbn, price, authorId);
            redirectAttributes.addFlashAttribute("message", "Book created successfully.");
            return "redirect:/books";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("title", title);
            model.addAttribute("isbn", isbn);
            model.addAttribute("price", price);
            model.addAttribute("authorId", authorId);
            return "books/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return bookService.findById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    model.addAttribute("authors", authorService.findAll());
                    return "books/edit";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Book not found.");
                    return "redirect:/books";
                });
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String isbn,
                         @RequestParam String price,
                         @RequestParam Long authorId,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        try {
            bookService.update(id, title, isbn, price, authorId);
            redirectAttributes.addFlashAttribute("message", "Book updated successfully.");
            return "redirect:/books";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return bookService.findById(id)
                    .map(book -> {
                        model.addAttribute("book", book);
                        model.addAttribute("authors", authorService.findAll());
                        return "books/edit";
                    })
                    .orElse("redirect:/books");
        }
    }
}
