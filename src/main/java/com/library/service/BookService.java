package com.library.service;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;

import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> getAllBooks();
    Optional<Book> getBookById(Long id);
    Book saveBook(Book book);
    Book updateBook(Long id, Book updatedBook);
    void deleteBook(Long id);
    List<BookAuthorDTO> getAllBooksWithAuthors();
    List<Book> getBooksByAuthor(Long authorId);
    boolean isbnExists(String isbn);
}
