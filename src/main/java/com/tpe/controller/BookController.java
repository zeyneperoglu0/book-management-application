package com.tpe.controller;

import com.tpe.domain.Book;

import com.tpe.dto.BookDTO;
import com.tpe.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;


    @GetMapping
    public ResponseEntity<List<Book>>getAll(){
      List<Book> bookList= bookService.getAll();

        return ResponseEntity.ok(bookList);
    }

    @PostMapping
    public ResponseEntity<Map<String,String>> createBook(@Valid @RequestBody Book book){

        bookService.createBook(book);
        Map<String,String> map = new HashMap<>();
                map.put("mesaage: " ,"Book is created successfully");
        map.put("status","true");
        return  new ResponseEntity<>(map, HttpStatus.CREATED);
    }

   @GetMapping("/query")
   public ResponseEntity<Book> findBookByQueryParam(@RequestParam("id") Long id){

    Book book= bookService.findBook(id);


       return  ResponseEntity.ok(book);

   }

@GetMapping("/{id}")
public ResponseEntity<Book>  findBookByPathVariable(@PathVariable("id") Long id){

        Book book = bookService.findBook(id);
        return ResponseEntity.ok(book);
}

@DeleteMapping("/{id}")
public ResponseEntity<Map<String,String>> deleteBook(@PathVariable Long id){
    bookService.deleteBook(id);
        Map<String,String> map = new HashMap<>();
    map.put("mesaage: " ,"Book is deleted successfully");
    map.put("status","true");
    return  new ResponseEntity<>(map, HttpStatus.OK);
}

@PutMapping("/{id}")
public ResponseEntity<Map<String,String>> updateBook(@PathVariable("id") Long id, @RequestBody BookDTO bookDTO){
        bookService.updateBook(bookDTO,id);
    Map<String,String> map = new HashMap<>();
    map.put("mesaage: " ,"Book is updated successfully");
    map.put("status","true");
    return  new ResponseEntity<>(map, HttpStatus.OK);
    }

 /*   @GetMapping("/page")
public ResponseEntity<Page<Book>> getAllWithPage(
            @RequestParam(value = "page" , required = false,defaultValue = "0") int page,
            @RequestParam(value = "size",required = false,defaultValue = "10") int size,
            @RequestParam(value = "sort",required = false,defaultValue = "id")String prop,
            @RequestParam(value = "direction",required = false,defaultValue = "ASC")Sort.Direction direction
            ){
        Pageable pageable = PageRequest.of(page,size,Sort.by(direction,prop));
        Page<Book> bookPage = bookService.getAllWithPage(pageable);

        return ResponseEntity.ok(bookPage);

    }
*/
    @GetMapping("/page")
    public ResponseEntity<Page<Book>> getAllWithPage(
            @PageableDefault(page = 0,size = 10,sort = "id",direction = Sort.Direction.ASC) Pageable pageable)
    {


     Page<Book> bookPage = bookService.getAllWithPage(pageable);
     return ResponseEntity.ok(bookPage);

    }

@GetMapping("/queryauthor")
    public ResponseEntity<List<Book>> getBooksByAuthor(@RequestParam String author){

 List<Book> books = bookService.findByAuthor(author);
 return ResponseEntity.ok(books);

}

@GetMapping("/query/year/{publishedyear}")
public ResponseEntity<List<Book>> getBooksWithPubYear(@PathVariable("publishedyear") LocalDate publishedyear){

  List<Book> books = bookService.findByPubYear(publishedyear);

  return ResponseEntity.ok(books);

}


@GetMapping("/query/dto")
public ResponseEntity<BookDTO> getBookDtoById(@RequestParam("id") Long id){
       BookDTO bookDTO= bookService.findBookDtoById(id);
        return ResponseEntity.ok(bookDTO);
}

}
