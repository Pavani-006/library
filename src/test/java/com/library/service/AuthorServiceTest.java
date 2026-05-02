package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AuthorServiceImpl using JUnit 5 and Mockito.
 */
@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorService;

    private Author author1;
    private Author author2;

    @BeforeEach
    void setUp() {
        author1 = new Author("George Orwell", "British", "Novelist", 1903);
        author1.setId(1L);
        author2 = new Author("J.K. Rowling", "British", "Fantasy author", 1965);
        author2.setId(2L);
    }

    @Test
    void testGetAllAuthors() {
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author1, author2));

        List<Author> authors = authorService.getAllAuthors();

        assertThat(authors).hasSize(2);
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    void testGetAuthorById_Found() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));

        Optional<Author> result = authorService.getAuthorById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("George Orwell");
    }

    @Test
    void testGetAuthorById_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Author> result = authorService.getAuthorById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    void testSaveAuthor() {
        when(authorRepository.save(any(Author.class))).thenReturn(author1);

        Author saved = authorService.saveAuthor(author1);

        assertThat(saved).isNotNull();
        assertThat(saved.getName()).isEqualTo("George Orwell");
        verify(authorRepository).save(author1);
    }

    @Test
    void testUpdateAuthor_Success() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author1));
        when(authorRepository.save(any(Author.class))).thenReturn(author1);

        Author updates = new Author("George Orwell Updated", "Irish", "Updated bio", 1903);
        Author result = authorService.updateAuthor(1L, updates);

        assertThat(result).isNotNull();
        verify(authorRepository).save(any(Author.class));
    }

    @Test
    void testUpdateAuthor_NotFound_ThrowsException() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.updateAuthor(99L, author1))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("not found");
    }

    @Test
    void testDeleteAuthor() {
        doNothing().when(authorRepository).deleteById(1L);

        authorService.deleteAuthor(1L);

        verify(authorRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetAuthorsByNationality() {
        when(authorRepository.findByNationality("British"))
                .thenReturn(Arrays.asList(author1, author2));

        List<Author> british = authorService.getAuthorsByNationality("British");

        assertThat(british).hasSize(2);
        assertThat(british).extracting(Author::getNationality).containsOnly("British");
    }
}
