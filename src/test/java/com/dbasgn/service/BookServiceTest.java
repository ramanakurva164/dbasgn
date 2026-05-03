package com.dbasgn.service;

import com.dbasgn.dto.BookAuthorRow;
import com.dbasgn.entity.Author;
import com.dbasgn.entity.Book;
import com.dbasgn.repository.AuthorRepository;
import com.dbasgn.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void findAllJoinedWithAuthor_delegatesToInnerJoinQuery() {
        BookAuthorRow row = new BookAuthorRow(1L, "T", "I", new BigDecimal("1.00"), 2L, "A", "a@x");
        when(bookRepository.findAllBookAuthorRowsInnerJoin()).thenReturn(List.of(row));
        assertThat(bookService.findAllJoinedWithAuthor()).containsExactly(row);
        verify(bookRepository).findAllBookAuthorRowsInnerJoin();
    }

    @Test
    void create_throwsWhenAuthorMissing() {
        when(authorRepository.findById(99L)).thenReturn(java.util.Optional.empty());
        assertThatThrownBy(() -> bookService.create("t", "i", "10", 99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Author not found");
    }

    @Test
    void update_throwsWhenBookMissing() {
        when(bookRepository.findById(1L)).thenReturn(java.util.Optional.empty());
        assertThatThrownBy(() -> bookService.update(1L, "t", "i", "10", 2L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Book not found");
    }

    @Test
    void create_persistsBook() {
        Author author = new Author();
        author.setId(3L);
        when(authorRepository.findById(3L)).thenReturn(java.util.Optional.of(author));
        when(bookRepository.save(org.mockito.ArgumentMatchers.any(Book.class))).thenAnswer(invocation -> {
            Book b = invocation.getArgument(0);
            b.setId(7L);
            return b;
        });

        Book saved = bookService.create(" Title ", " ISBN-99 ", "19.50", 3L);
        assertThat(saved.getId()).isEqualTo(7L);
        assertThat(saved.getTitle()).isEqualTo("Title");
        assertThat(saved.getIsbn()).isEqualTo("ISBN-99");
        assertThat(saved.getPrice()).isEqualByComparingTo("19.50");
        assertThat(saved.getAuthor()).isSameAs(author);
    }
}
