package com.cognizant.week2;

import com.cognizant.week2.service.BookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class SpringCoreApplication {

    public static void main(String[] args) {
        System.out.println("Starting Spring Core & Maven Boot Application...");
        SpringApplication.run(SpringCoreApplication.class, args);
    }

    @Bean
    public CommandLineRunner runner(BookService bookService) {
        return args -> {
            System.out.println("--- Spring Core IoC Container Initialized ---");
            List<String> books = bookService.getBookCatalog();
            System.out.println("Retrieved Books: " + books);
            System.out.println("--- Spring Core Demonstration Complete ---");
        };
    }
}
