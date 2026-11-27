package com.example.library2probarapi.controller;

import com.example.library2probarapi.dto.BookRequest;
import com.example.library2probarapi.model.Book;
import com.example.library2probarapi.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService=bookService;
    }

    @PostMapping
    public ResponseEntity<Book> create (@Valid @RequestBody BookRequest bookRequest){
        Book created = bookService.create(bookRequest);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }
    @GetMapping("/{id}")
    public Book findById(@PathVariable Long id){
        return bookService.findById(id);
    }
    @GetMapping
    public List<Book> findAll(){
        return bookService.findAll();
    }
    @PutMapping("/{id}")
    public Book uptade(@PathVariable Long id, @Valid @RequestBody BookRequest bookRequest){
        return bookService.update(id,bookRequest);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        bookService.delete(id);
    }
}
