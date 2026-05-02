package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Book entity.
 * Extends JpaRepository for standard CRUD operations.
 * Includes a custom INNER JOIN query.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Custom query: find books by genre
    List<Book> findByGenre(String genre);

    // Custom query: find books by author ID
    List<Book> findByAuthorId(Long authorId);

    // Custom query: find books published in a given year
    List<Book> findByPublicationYear(Integer year);

    /**
     * Custom INNER JOIN query between Book and Author entities.
     * Returns a list of BookAuthorDTO containing details from both tables.
     * This performs an INNER JOIN, so only books that have a valid author are returned.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publicationYear, b.isbn, b.availableCopies, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a ORDER BY a.name, b.title")
    List<BookAuthorDTO> findAllBooksWithAuthors();

    /**
     * Custom INNER JOIN query filtered by genre.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publicationYear, b.isbn, b.availableCopies, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a WHERE b.genre = :genre ORDER BY a.name")
    List<BookAuthorDTO> findBooksByGenreWithAuthor(@Param("genre") String genre);

    // Check if ISBN already exists (for integrity validation)
    boolean existsByIsbn(String isbn);
}
