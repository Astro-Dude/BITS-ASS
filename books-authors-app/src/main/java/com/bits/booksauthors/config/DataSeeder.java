package com.bits.booksauthors.config;

import com.bits.booksauthors.entity.Author;
import com.bits.booksauthors.entity.Book;
import com.bits.booksauthors.repository.AuthorRepository;
import com.bits.booksauthors.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(AuthorRepository authorRepo, BookRepository bookRepo) {
        return args -> {
            if (authorRepo.count() > 0) return;

            Author a1  = new Author("J.K. Rowling",       "British",   1965);
            Author a2  = new Author("George Orwell",      "British",   1903);
            Author a3  = new Author("Harper Lee",         "American",  1926);
            Author a4  = new Author("F. Scott Fitzgerald","American",  1896);
            Author a5  = new Author("Jane Austen",        "British",   1775);
            Author a6  = new Author("Leo Tolstoy",        "Russian",   1828);
            Author a7  = new Author("Gabriel Garcia Marquez","Colombian",1927);
            Author a8  = new Author("Haruki Murakami",    "Japanese",  1949);
            Author a9  = new Author("Chimamanda Ngozi Adichie","Nigerian",1977);
            Author a10 = new Author("Yuval Noah Harari",  "Israeli",   1976);

            authorRepo.saveAll(List.of(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10));

            bookRepo.saveAll(List.of(
                    new Book("Harry Potter and the Sorcerer's Stone", "978-0590353427", 1997, "Fantasy", a1),
                    new Book("1984",                                  "978-0451524935", 1949, "Dystopian", a2),
                    new Book("Animal Farm",                           "978-0451526342", 1945, "Political Satire", a2),
                    new Book("To Kill a Mockingbird",                 "978-0061120084", 1960, "Fiction", a3),
                    new Book("The Great Gatsby",                      "978-0743273565", 1925, "Classic", a4),
                    new Book("Pride and Prejudice",                   "978-1503290563", 1813, "Romance", a5),
                    new Book("War and Peace",                         "978-1400079988", 1869, "Historical", a6),
                    new Book("One Hundred Years of Solitude",         "978-0060883287", 1967, "Magical Realism", a7),
                    new Book("Norwegian Wood",                        "978-0375704024", 1987, "Fiction", a8),
                    new Book("Sapiens: A Brief History of Humankind", "978-0062316097", 2011, "Non-fiction", a10)
            ));
        };
    }
}
