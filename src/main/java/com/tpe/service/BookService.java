package com.tpe.service;

import com.tpe.domain.Book;
import com.tpe.dto.BookDTO;
import com.tpe.exception.ConflictException;
import com.tpe.exception.ResourceNotFoundException;
import com.tpe.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAll() {
        List<Book> bookList = bookRepository.findAll();
      /*  if (bookList.isEmpty()) {
            throw new ResourceNotFoundException("Book list is empty!");
        }*/
        return bookList;
    }

    public void createBook(Book book) {

        if (bookRepository.existsByIsbn(book.getIsbn())) {
            throw new ConflictException("Please provide valid isbn");
        }
        bookRepository.save(book);
    }


    public Book findBook(Long id) {

        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book is not found by id: " + id));
        return book;
    }


    public void deleteBook(Long id) {

        Book book = findBook(id);
        bookRepository.delete(book);

    }

    public void updateBook(BookDTO bookDTO, Long id) {

        Book book = findBook(id);


        if (bookDTO.getTitle() != null) {
            book.setTitle(bookDTO.getTitle());
        }

        if (bookDTO.getAuthor() != null) {
            book.setAuthor(bookDTO.getAuthor());
        }
        if (bookDTO.getIsbn() != null) {
            boolean existIsbn = bookRepository.existsByIsbn(bookDTO.getIsbn());

            if (existIsbn && !bookDTO.getIsbn().equals(book.getIsbn())) {
                throw new ConflictException("This is already used isbn : " + bookDTO.getIsbn());
            }
            book.setIsbn(bookDTO.getIsbn());
        }

        if (bookDTO.getPublishedYear() != null) {
            book.setPublishedYear(bookDTO.getPublishedYear());
        }

        if (bookDTO.getPageCount() != null) {
            book.setPageCount(bookDTO.getPageCount());
        }

        bookRepository.save(book);
    }

public Page<Book> getAllWithPage(Pageable pageable){
       return bookRepository.findAll(pageable);

}

public List<Book> findByAuthor(String author){

   return bookRepository.findByAuthor(author);

}

public List<Book> findByPubYear(LocalDate pubYear){
       return bookRepository.findAllBooksWithPubYear(pubYear);

}

public BookDTO findBookDtoById(Long id){

  return  bookRepository.findBookDtoById(id).orElseThrow(()->
        new  ResourceNotFoundException("Book not found by id: " + id));


}

}
