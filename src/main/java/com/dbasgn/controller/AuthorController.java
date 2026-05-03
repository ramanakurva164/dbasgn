package com.dbasgn.controller;

import com.dbasgn.entity.Author;
import com.dbasgn.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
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
    public String newForm(Model model) {
        model.addAttribute("author", new Author());
        return "authors/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("author") Author author,
                         BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "authors/form";
        }
        if (authorService.emailExistsForAnother(null, author.getEmail())) {
            bindingResult.rejectValue("email", "email.duplicate", "Email is already used by another author.");
            return "authors/form";
        }
        authorService.save(author);
        redirectAttributes.addFlashAttribute("message", "Author created successfully.");
        return "redirect:/authors";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return authorService.findById(id)
                .map(author -> {
                    model.addAttribute("author", author);
                    return "authors/edit";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Author not found.");
                    return "redirect:/authors";
                });
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("author") Author author,
                         BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            author.setId(id);
            return "authors/edit";
        }
        if (authorService.emailExistsForAnother(id, author.getEmail())) {
            bindingResult.rejectValue("email", "email.duplicate", "Email is already used by another author.");
            author.setId(id);
            return "authors/edit";
        }
        return authorService.findById(id)
                .map(existing -> {
                    existing.setName(author.getName());
                    existing.setEmail(author.getEmail());
                    authorService.save(existing);
                    redirectAttributes.addFlashAttribute("message", "Author updated successfully.");
                    return "redirect:/authors";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Author not found.");
                    return "redirect:/authors";
                });
    }
}
