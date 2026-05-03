package com.dbasgn.service;

import com.dbasgn.dto.BookAuthorRow;
import com.dbasgn.entity.Author;
import com.dbasgn.entity.Book;
import com.dbasgn.repository.AuthorRepository;
import com.dbasgn.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<BookAuthorRow> findAllJoinedWithAuthor() {
        return bookRepository.findAllBookAuthorRowsInnerJoin();
    }

    @Transactional(readOnly = true)
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Transactional
    public Book create(String title, String isbn, String priceText, Long authorId) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + authorId));
        Book book = new Book();
        book.setTitle(title.trim());
        book.setIsbn(isbn.trim());
        book.setPrice(new java.math.BigDecimal(priceText.trim()));
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    @Transactional
    public Book update(Long id, String title, String isbn, String priceText, Long authorId) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + id));
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + authorId));
        book.setTitle(title.trim());
        book.setIsbn(isbn.trim());
        book.setPrice(new java.math.BigDecimal(priceText.trim()));
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    @Transactional(readOnly = true)
    public boolean isbnTakenByAnother(Long excludeBookId, String isbn) {
        if (isbn == null || isbn.isBlank()) {
            return false;
        }
        return bookRepository.findByIsbn(isbn.trim())
                .map(b -> excludeBookId == null || !b.getId().equals(excludeBookId))
                .orElse(false);
    }
}
