package com.library.entity;

/**
 * DTO (Data Transfer Object) used to hold the result of the
 * inner join query between Book and Author entities.
 */
public class BookAuthorDTO {

    private Long bookId;
    private String bookTitle;
    private String genre;
    private Integer publicationYear;
    private String isbn;
    private Integer availableCopies;
    private Long authorId;
    private String authorName;
    private String nationality;

    public BookAuthorDTO(Long bookId, String bookTitle, String genre,
                         Integer publicationYear, String isbn, Integer availableCopies,
                         Long authorId, String authorName, String nationality) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.genre = genre;
        this.publicationYear = publicationYear;
        this.isbn = isbn;
        this.availableCopies = availableCopies;
        this.authorId = authorId;
        this.authorName = authorName;
        this.nationality = nationality;
    }

    // Getters
    public Long getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public String getGenre() { return genre; }
    public Integer getPublicationYear() { return publicationYear; }
    public String getIsbn() { return isbn; }
    public Integer getAvailableCopies() { return availableCopies; }
    public Long getAuthorId() { return authorId; }
    public String getAuthorName() { return authorName; }
    public String getNationality() { return nationality; }
}
