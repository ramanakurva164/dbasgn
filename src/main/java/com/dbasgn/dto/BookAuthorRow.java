package com.dbasgn.dto;

import java.math.BigDecimal;

/**
 * Projection row returned by {@link com.dbasgn.repository.BookRepository#findAllBookAuthorRowsInnerJoin()}.
 */
public class BookAuthorRow {

    private final Long bookId;
    private final String bookTitle;
    private final String isbn;
    private final BigDecimal price;
    private final Long authorId;
    private final String authorName;
    private final String authorEmail;

    public BookAuthorRow(Long bookId, String bookTitle, String isbn, BigDecimal price,
                         Long authorId, String authorName, String authorEmail) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.isbn = isbn;
        this.price = price;
        this.authorId = authorId;
        this.authorName = authorName;
        this.authorEmail = authorEmail;
    }

    public Long getBookId() {
        return bookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getIsbn() {
        return isbn;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getAuthorEmail() {
        return authorEmail;
    }
}
