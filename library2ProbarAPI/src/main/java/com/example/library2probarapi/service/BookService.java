package com.example.library2probarapi.service;

import com.example.library2probarapi.dto.BookRequest;
import com.example.library2probarapi.exception.BookNotFoundedException;
import com.example.library2probarapi.exception.DuplicateTittleExeption;
import com.example.library2probarapi.model.Book;
import com.example.library2probarapi.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService (BookRepository bookRepository){
        this.bookRepository=bookRepository;
    }
    public Optional<Book> findByAuthor(String author){
        return bookRepository.findByAuthor(author);
    }
    public Optional<Book> findByTittle(String title){
        return bookRepository.findByTittle(title);
    }
    public List<Book> findAll(){
        return bookRepository.findAll();
    }
    public Book create(BookRequest request){
        Book book = new Book(null,request.author(), request.title(), request.year());
        return bookRepository.save(book);
    }
    public Book findById(Long id){

        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundedException(id));
    }
    public Book update(Long id, BookRequest bookRequest){
        if(!bookRepository.existsById(id)){
            throw new BookNotFoundedException(id);
        }
       /*
        if (!bookRepository.isTittleDuplicated(bookRequest.title())){
         throw new DuplicateTittleExeption(bookRequest.title());
        }
        */

        Book uptadedBook = new Book(id, bookRequest.author(), bookRequest.title(), bookRequest.year());
        return bookRepository.save(uptadedBook);
    }
    public void delete(Long id){
        if(bookRepository.existsById(id)){
            bookRepository.deleteById(id);
        }else {
           throw new BookNotFoundedException(id);
        }
    }
}
