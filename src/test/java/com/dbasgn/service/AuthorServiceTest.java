package com.dbasgn.service;

import com.dbasgn.entity.Author;
import com.dbasgn.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @Test
    void findAll_delegatesToRepository() {
        Author a = new Author();
        a.setId(1L);
        a.setName("Test");
        when(authorRepository.findAll()).thenReturn(List.of(a));
        assertThat(authorService.findAll()).containsExactly(a);
        verify(authorRepository).findAll();
    }

    @Test
    void save_delegatesToRepository() {
        Author a = new Author();
        a.setName("Saved");
        when(authorRepository.save(any(Author.class))).thenAnswer(invocation -> {
            Author arg = invocation.getArgument(0);
            arg.setId(5L);
            return arg;
        });
        Author saved = authorService.save(a);
        assertThat(saved.getId()).isEqualTo(5L);
        verify(authorRepository).save(a);
    }

    @Test
    void emailExistsForAnother_trueWhenOtherHasEmail() {
        Author other = new Author();
        other.setId(2L);
        other.setEmail("dup@example.com");
        when(authorRepository.findByEmailIgnoreCase("dup@example.com")).thenReturn(Optional.of(other));
        assertThat(authorService.emailExistsForAnother(1L, "dup@example.com")).isTrue();
    }

    @Test
    void emailExistsForAnother_falseWhenSameAuthor() {
        Author self = new Author();
        self.setId(1L);
        self.setEmail("me@example.com");
        when(authorRepository.findByEmailIgnoreCase("me@example.com")).thenReturn(Optional.of(self));
        assertThat(authorService.emailExistsForAnother(1L, "me@example.com")).isFalse();
    }
}
