package com.dbasgn.repository;

import com.dbasgn.dto.BookAuthorRow;
import com.dbasgn.entity.Author;
import com.dbasgn.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @BeforeEach
    void reset() {
        bookRepository.deleteAllInBatch();
        authorRepository.deleteAllInBatch();
    }

    @Test
    void findAllBookAuthorRowsInnerJoin_returnsJoinedRows() {
        Author a1 = new Author();
        a1.setName("Join Author A");
        a1.setEmail("join-a@example.com");
        Author a2 = new Author();
        a2.setName("Join Author B");
        a2.setEmail("join-b@example.com");
        authorRepository.saveAll(List.of(a1, a2));

        Book b1 = new Book();
        b1.setTitle("Joined Title One");
        b1.setIsbn("JOIN-ISBN-1");
        b1.setPrice(new BigDecimal("12.00"));
        b1.setAuthor(a1);

        Book b2 = new Book();
        b2.setTitle("Joined Title Two");
        b2.setIsbn("JOIN-ISBN-2");
        b2.setPrice(new BigDecimal("15.50"));
        b2.setAuthor(a2);

        bookRepository.saveAll(List.of(b1, b2));

        List<BookAuthorRow> rows = bookRepository.findAllBookAuthorRowsInnerJoin();
        assertThat(rows).hasSize(2);
        assertThat(rows.stream().map(BookAuthorRow::getBookTitle))
                .containsExactlyInAnyOrder("Joined Title One", "Joined Title Two");
        assertThat(rows.stream().map(BookAuthorRow::getAuthorName))
                .containsExactlyInAnyOrder("Join Author A", "Join Author B");
    }
}
