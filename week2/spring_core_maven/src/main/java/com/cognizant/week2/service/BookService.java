package com.cognizant.week2.service;

import com.cognizant.week2.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    // Exercise 2 & 7: Constructor Injection
    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<String> getBookCatalog() {
        System.out.println("[BookService] Fetching book catalog from injected repository...");
        return bookRepository.findAllBooks();
    }
}
