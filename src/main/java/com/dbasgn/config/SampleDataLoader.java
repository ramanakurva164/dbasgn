package com.dbasgn.config;

import com.dbasgn.entity.Author;
import com.dbasgn.entity.Book;
import com.dbasgn.repository.AuthorRepository;
import com.dbasgn.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Configuration
@Profile("!test")
public class SampleDataLoader {

    @Bean
    CommandLineRunner loadSampleAuthorsAndBooks(AuthorRepository authorRepository, BookRepository bookRepository) {
        return args -> {
            if (authorRepository.count() > 0) {
                return;
            }

            List<Author> authors = new ArrayList<>();
            authors.add(author("Ada Lovelace", "ada@example.com"));
            authors.add(author("Alan Turing", "alan@example.com"));
            authors.add(author("Grace Hopper", "grace@example.com"));
            authors.add(author("Edsger Dijkstra", "edsger@example.com"));
            authors.add(author("Donald Knuth", "don@example.com"));
            authors.add(author("Barbara Liskov", "barbara@example.com"));
            authors.add(author("James Gosling", "james@example.com"));
            authors.add(author("Margaret Hamilton", "margaret@example.com"));
            authors.add(author("Ken Thompson", "ken@example.com"));
            authors.add(author("Dennis Ritchie", "dennis@example.com"));
            authorRepository.saveAll(authors);

            List<Book> books = new ArrayList<>();
            books.add(book("Notes on the Analytical Engine", "ISBN-0001", "29.99", authors.get(0)));
            books.add(book("On Computable Numbers", "ISBN-0002", "34.50", authors.get(1)));
            books.add(book("Compilers and Compilation", "ISBN-0003", "44.00", authors.get(2)));
            books.add(book("A Discipline of Programming", "ISBN-0004", "39.95", authors.get(3)));
            books.add(book("The Art of Computer Programming I", "ISBN-0005", "59.99", authors.get(4)));
            books.add(book("Programming with Abstract Data Types", "ISBN-0006", "42.00", authors.get(5)));
            books.add(book("The Java Language Specification", "ISBN-0007", "49.50", authors.get(6)));
            books.add(book("Apollo Guidance Software", "ISBN-0008", "55.00", authors.get(7)));
            books.add(book("Unix Programmer's Manual", "ISBN-0009", "24.00", authors.get(8)));
            books.add(book("The C Programming Language", "ISBN-0010", "31.50", authors.get(9)));
            bookRepository.saveAll(books);
        };
    }

    private static Author author(String name, String email) {
        Author a = new Author();
        a.setName(name);
        a.setEmail(email);
        return a;
    }

    private static Book book(String title, String isbn, String price, Author author) {
        Book b = new Book();
        b.setTitle(title);
        b.setIsbn(isbn);
        b.setPrice(new BigDecimal(price));
        b.setAuthor(author);
        return b;
    }
}
