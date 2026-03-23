package com.tpe.domain;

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
@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @NotBlank(message = "Title can not be blank")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Author can not be blank")
    @Column(nullable = false)
    private String author;

    @NotNull(message = "Page count can not be null")
    @Column(nullable = false)
    private Integer pageCount;

    @NotBlank(message = "isbn can not be blank")
    @Column(unique = true,nullable = false)
    private String isbn;

    @Setter(AccessLevel.NONE)
    private LocalDateTime createDate =LocalDateTime.now();

    private LocalDate publishedYear;

}
