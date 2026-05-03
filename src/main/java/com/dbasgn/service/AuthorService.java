package com.dbasgn.service;

import com.dbasgn.entity.Author;
import com.dbasgn.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional(readOnly = true)
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Author> findById(Long id) {
        return authorRepository.findById(id);
    }

    @Transactional
    public Author save(Author author) {
        return authorRepository.save(author);
    }

    @Transactional(readOnly = true)
    public boolean emailExistsForAnother(Long excludeId, String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return authorRepository.findByEmailIgnoreCase(email.trim())
                .map(a -> excludeId == null || !a.getId().equals(excludeId))
                .orElse(false);
    }
}
