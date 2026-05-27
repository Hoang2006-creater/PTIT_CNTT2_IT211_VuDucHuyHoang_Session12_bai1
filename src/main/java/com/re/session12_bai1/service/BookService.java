package com.re.session12_bai1.service;
import com.re.session12_bai1.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    public List<Book> getAllBooks() {
        return books;
    }

    public Optional<Book> getBookById(Long id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public Book addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
        return book;
    }

    public Optional<Book> updateBook(Long id, Book newBook) {
        return getBookById(id).map(b -> {
            b.setTitle(newBook.getTitle());
            b.setAuthor(newBook.getAuthor());
            b.setPrice(newBook.getPrice());
            return b;
        });
    }

    public boolean deleteBook(Long id) {
        return books.removeIf(b -> b.getId().equals(id));
    }
}