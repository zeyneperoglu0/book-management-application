package com.tpe.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class BookDTO {

    private Long id;

    @NotBlank(message = "Title can not be blank")

    private String title;

    @NotBlank(message = "Author can not be blank")

    private String author;

    @NotNull(message = "Page count can not be null")

    private Integer pageCount;
    @NotBlank(message = "isbn can not be blank")
    private String isbn;

    private LocalDateTime createDate =LocalDateTime.now();

    private LocalDate publishedYear;

    public BookDTO(Book book) {
        this.id = book.getId();
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.pageCount = book.getPageCount();
        this.isbn = book.getIsbn();
        this.createDate = book.getCreateDate();
        this.publishedYear =book.getPublishedYear();
    }
}
