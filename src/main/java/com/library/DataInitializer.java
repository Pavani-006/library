package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Populates the database with 10 sample Authors and 10 sample Books on startup.
 */
@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(AuthorRepository authorRepository, BookRepository bookRepository) {
        return args -> {
            // ---- 10 Authors ----
            Author a1 = authorRepository.save(new Author("George Orwell",      "British",  "English novelist known for dystopian fiction.",     1903));
            Author a2 = authorRepository.save(new Author("J.K. Rowling",       "British",  "Author of the Harry Potter fantasy series.",         1965));
            Author a3 = authorRepository.save(new Author("Mark Twain",         "American", "American writer known for satirical novels.",        1835));
            Author a4 = authorRepository.save(new Author("Agatha Christie",    "British",  "Queen of crime, master of mystery novels.",          1890));
            Author a5 = authorRepository.save(new Author("Leo Tolstoy",        "Russian",  "Russian author of epic literary novels.",            1828));
            Author a6 = authorRepository.save(new Author("Ernest Hemingway",   "American", "Nobel Prize winning American author.",               1899));
            Author a7 = authorRepository.save(new Author("Jane Austen",        "British",  "English novelist of romantic fiction.",              1775));
            Author a8 = authorRepository.save(new Author("Gabriel Garcia Marquez", "Colombian", "Pioneer of magical realism literature.",        1927));
            Author a9 = authorRepository.save(new Author("Fyodor Dostoevsky", "Russian",  "Russian novelist exploring psychological themes.",   1821));
            Author a10 = authorRepository.save(new Author("Haruki Murakami",   "Japanese", "Japanese contemporary fiction author.",              1949));

            // ---- 10 Books ----
            bookRepository.save(new Book("1984",                      "Dystopian",  1949, "978-0451524935", 5,  a1));
            bookRepository.save(new Book("Animal Farm",               "Satire",     1945, "978-0451526342", 3,  a1));
            bookRepository.save(new Book("Harry Potter and the Sorcerer's Stone", "Fantasy", 1997, "978-0590353427", 10, a2));
            bookRepository.save(new Book("The Adventures of Tom Sawyer", "Adventure", 1876, "978-0143039563", 4, a3));
            bookRepository.save(new Book("Murder on the Orient Express", "Mystery",  1934, "978-0062693662", 6, a4));
            bookRepository.save(new Book("War and Peace",             "Historical", 1869, "978-0199232765", 2, a5));
            bookRepository.save(new Book("The Old Man and the Sea",   "Literary",   1952, "978-0684801223", 7, a6));
            bookRepository.save(new Book("Pride and Prejudice",       "Romance",    1813, "978-0141439518", 8, a7));
            bookRepository.save(new Book("One Hundred Years of Solitude", "Magical Realism", 1967, "978-0060883287", 4, a8));
            bookRepository.save(new Book("Norwegian Wood",            "Literary",   1987, "978-0375704024", 5, a10));

            System.out.println("=== Sample data loaded: 10 Authors + 10 Books ===");
        };
    }
}
