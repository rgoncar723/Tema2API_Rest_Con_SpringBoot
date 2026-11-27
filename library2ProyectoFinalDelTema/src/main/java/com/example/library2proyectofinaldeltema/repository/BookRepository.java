package com.example.library2proyectofinaldeltema.repository;

import com.example.library2proyectofinaldeltema.model.Book;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@Repository
public class BookRepository {
    private final Map<Long, Book> bookMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public List<Book> findAll(){
        return bookMap.values().stream()
                .sorted(Comparator.comparing(Book::id))
                .toList();
    }
    public Optional<Book> findById(Long id){
        return Optional.ofNullable(bookMap.get(id));
    }

    public boolean existsById(Long id){
        return bookMap.containsKey(id);
    }

    public void deleteById(Long id){
        bookMap.remove(id);
    }

    public List<Book> findsByTittle(String tittle){
        return findAll()
                .stream()
                .filter(b -> b.tittle().toLowerCase().contains(tittle.toLowerCase()))
                .toList();
    }
    public Book save (Book book){
        Long id = book.id() != null ? book.id() : idGenerator.incrementAndGet();
        Book saved = new Book(id, book.author(), book.tittle(), book.year());
        bookMap.put(id,saved);
        return saved;
    }

    public int getCount() {
        return bookMap.size();
    }


}
