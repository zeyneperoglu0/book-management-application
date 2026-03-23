package com.tpe.repository;

import com.tpe.domain.Book;
import com.tpe.dto.BookDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {

    boolean existsByIsbn(String isbn);

   List<Book> findByAuthor(String author);

@Query("SELECT b FROM Book b WHERE b.publishedYear =:pubYear")
List<Book> findAllBooksWithPubYear(@Param("pubYear") LocalDate pubYear);

@Query("SELECT new com.tpe.dto.BookDTO(b) FROM Book b WHERE b.id=:id ")
    Optional<BookDTO> findBookDtoById(@Param("id") Long id);









}
