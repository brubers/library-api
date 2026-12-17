package com.bruna.library_api.book;

import com.bruna.library_api.book.dto.BookRequest;
import com.bruna.library_api.book.dto.BookResponse;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController (BookService bookService){
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookRequest bookRequest){
        BookResponse bookResponse = bookService.createBook(bookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(bookResponse);
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> findAllBooks(){
        List<BookResponse> books = bookService.findAllBooks();
        return ResponseEntity.ok().body(books);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<BookResponse> findBookById(@PathVariable Long id){
        BookResponse bookResponse = bookService.findBookById(id);
        return ResponseEntity.ok().body(bookResponse);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<BookResponse> updateBook(@PathVariable Long id, @Valid @RequestBody BookRequest bookRequest){
        BookResponse bookResponse = bookService.updateBook(bookRequest, id);
        return ResponseEntity.ok().body(bookResponse);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build(); //success, no need to have a body
    }


}
