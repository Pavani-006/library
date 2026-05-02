package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for BookServiceImpl using JUnit 5 and Mockito.
 * Mocks the repository layer to test business logic in isolation.
 */
@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookServiceImpl bookService;

    private Author author;
    private Book book1;
    private Book book2;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", "British", "Novelist", 1903);
        author.setId(1L);

        book1 = new Book("1984", "Dystopian", 1949, "978-001", 5, author);
        book1.setId(1L);

        book2 = new Book("Animal Farm", "Satire", 1945, "978-002", 3, author);
        book2.setId(2L);
    }

    @Test
    void testGetAllBooks() {
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        List<Book> books = bookService.getAllBooks();

        assertThat(books).hasSize(2);
        assertThat(books.get(0).getTitle()).isEqualTo("1984");
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void testGetBookById_Found() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));

        Optional<Book> result = bookService.getBookById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("1984");
    }

    @Test
    void testGetBookById_NotFound() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Book> result = bookService.getBookById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    void testSaveBook_Success() {
        when(bookRepository.existsByIsbn("978-003")).thenReturn(false);
        when(bookRepository.save(any(Book.class))).thenReturn(book1);

        Book newBook = new Book("New Book", "Fiction", 2023, "978-003", 1, author);
        Book saved = bookService.saveBook(newBook);

        assertThat(saved).isNotNull();
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void testSaveBook_DuplicateIsbn_ThrowsException() {
        when(bookRepository.existsByIsbn("978-001")).thenReturn(true);

        Book duplicate = new Book("Duplicate", "Fiction", 2023, "978-001", 1, author);

        assertThatThrownBy(() -> bookService.saveBook(duplicate))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("978-001");

        verify(bookRepository, never()).save(any());
    }

    @Test
    void testUpdateBook_Success() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book1));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenReturn(book1);

        Book updated = new Book("1984 Updated", "Dystopian", 1950, "978-001", 7, author);
        updated.setAuthor(author);

        Book result = bookService.updateBook(1L, updated);

        assertThat(result).isNotNull();
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void testUpdateBook_NotFound_ThrowsException() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookService.updateBook(99L, book1))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("not found");
    }

    @Test
    void testGetAllBooksWithAuthors() {
        BookAuthorDTO dto = new BookAuthorDTO(1L, "1984", "Dystopian", 1949,
                "978-001", 5, 1L, "George Orwell", "British");
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(List.of(dto));

        List<BookAuthorDTO> result = bookService.getAllBooksWithAuthors();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getBookTitle()).isEqualTo("1984");
        assertThat(result.get(0).getAuthorName()).isEqualTo("George Orwell");
    }

    @Test
    void testIsbnExists() {
        when(bookRepository.existsByIsbn("978-001")).thenReturn(true);
        when(bookRepository.existsByIsbn("978-999")).thenReturn(false);

        assertThat(bookService.isbnExists("978-001")).isTrue();
        assertThat(bookService.isbnExists("978-999")).isFalse();
    }
}
