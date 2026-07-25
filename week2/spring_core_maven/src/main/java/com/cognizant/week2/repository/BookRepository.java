package com.cognizant.week2.repository;

import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class BookRepository {
    public List<String> findAllBooks() {
        return Arrays.asList("Clean Code", "Spring Boot in Action", "Effective Java", "Design Patterns");
    }
}
