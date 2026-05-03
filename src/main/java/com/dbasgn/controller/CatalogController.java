package com.dbasgn.controller;

import com.dbasgn.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CatalogController {

    private final BookService bookService;

    public CatalogController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * Read view backed by a repository inner join between Book and Author.
     */
    @GetMapping("/catalog")
    public String catalog(Model model) {
        model.addAttribute("rows", bookService.findAllJoinedWithAuthor());
        return "catalog";
    }
}
