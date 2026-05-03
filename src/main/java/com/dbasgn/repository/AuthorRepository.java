package com.dbasgn.repository;

import com.dbasgn.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    Optional<Author> findByEmailIgnoreCase(String email);
}
