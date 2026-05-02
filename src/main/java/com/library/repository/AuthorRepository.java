package com.library.repository;

import com.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Author entity.
 * Extends JpaRepository for standard CRUD operations.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Custom query: find authors by nationality
    List<Author> findByNationality(String nationality);

    // Custom query: find author by name (case-insensitive)
    Optional<Author> findByNameIgnoreCase(String name);

    // Custom query: find authors born after a given year
    @Query("SELECT a FROM Author a WHERE a.birthYear > :year ORDER BY a.birthYear ASC")
    List<Author> findAuthorsWithBirthYearAfter(@Param("year") Integer year);

    // Custom query: find authors who have books in a specific genre (INNER JOIN)
    @Query("SELECT DISTINCT a FROM Author a INNER JOIN a.books b WHERE b.genre = :genre")
    List<Author> findAuthorsByBookGenre(@Param("genre") String genre);
}
