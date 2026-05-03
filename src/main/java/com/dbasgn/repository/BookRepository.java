package com.dbasgn.repository;

import com.dbasgn.dto.BookAuthorRow;
import com.dbasgn.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    /**
     * Inner join between {@link Book} and {@link com.dbasgn.entity.Author} (only books with an author row).
     */
    @Query("""
            SELECT new com.dbasgn.dto.BookAuthorRow(
                b.id, b.title, b.isbn, b.price, a.id, a.name, a.email)
            FROM Book b INNER JOIN b.author a
            ORDER BY a.name ASC, b.title ASC
            """)
    List<BookAuthorRow> findAllBookAuthorRowsInnerJoin();
}
