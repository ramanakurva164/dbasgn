package com.dbasgn.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDataIntegrity(DataIntegrityViolationException ex,
                                      RedirectAttributes redirectAttributes,
                                      HttpServletRequest request) {
        String message = "Could not save: data conflicts with existing records (duplicate or invalid reference).";
        redirectAttributes.addFlashAttribute("error", message);
        String uri = request.getRequestURI();
        if (uri.contains("/authors")) {
            return "redirect:/authors";
        }
        if (uri.contains("/books")) {
            return "redirect:/books";
        }
        return "redirect:/catalog";
    }
}
