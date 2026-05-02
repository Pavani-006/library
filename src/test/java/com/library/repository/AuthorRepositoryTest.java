package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for AuthorRepository using JUnit 5 and Spring Data JPA test slice.
 * Uses an in-memory H2 database automatically.
 */
@DataJpaTest
class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        bookRepository.deleteAll();
        authorRepository.deleteAll();
        savedAuthor = authorRepository.save(
                new Author("George Orwell", "British", "English novelist.", 1903));
        authorRepository.save(
                new Author("J.K. Rowling", "British", "Fantasy author.", 1965));
        authorRepository.save(
                new Author("Mark Twain", "American", "Satirist.", 1835));
    }

    @Test
    void testSaveAndFindById() {
        Optional<Author> found = authorRepository.findById(savedAuthor.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    void testFindAll() {
        List<Author> authors = authorRepository.findAll();
        assertThat(authors).hasSize(3);
    }

    @Test
    void testFindByNationality() {
        List<Author> british = authorRepository.findByNationality("British");
        assertThat(british).hasSize(2);
        assertThat(british).extracting(Author::getNationality).containsOnly("British");
    }

    @Test
    void testFindByNameIgnoreCase() {
        Optional<Author> found = authorRepository.findByNameIgnoreCase("george orwell");
        assertThat(found).isPresent();
        assertThat(found.get().getBirthYear()).isEqualTo(1903);
    }

    @Test
    void testFindAuthorsWithBirthYearAfter() {
        List<Author> authors = authorRepository.findAuthorsWithBirthYearAfter(1900);
        assertThat(authors).hasSize(2); // Orwell 1903, Rowling 1965
        assertThat(authors).extracting(Author::getName).doesNotContain("Mark Twain");
    }

    @Test
    void testFindAuthorsByBookGenre() {
        Book book = new Book("1984", "Dystopian", 1949, "978-0451524935", 5, savedAuthor);
        bookRepository.save(book);

        List<Author> dystopianAuthors = authorRepository.findAuthorsByBookGenre("Dystopian");
        assertThat(dystopianAuthors).hasSize(1);
        assertThat(dystopianAuthors.get(0).getName()).isEqualTo("George Orwell");
    }

    @Test
    void testUpdateAuthor() {
        savedAuthor.setNationality("Irish");
        Author updated = authorRepository.save(savedAuthor);
        assertThat(updated.getNationality()).isEqualTo("Irish");
    }

    @Test
    void testDeleteAuthor() {
        authorRepository.deleteById(savedAuthor.getId());
        assertThat(authorRepository.findById(savedAuthor.getId())).isEmpty();
    }
}
