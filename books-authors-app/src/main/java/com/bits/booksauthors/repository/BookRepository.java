package com.bits.booksauthors.repository;

import com.bits.booksauthors.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b INNER JOIN FETCH b.author a ORDER BY b.title ASC")
    List<Book> findAllWithAuthors();

    @Query("SELECT b.title AS bookTitle, b.isbn AS isbn, b.publishedYear AS publishedYear, " +
            "b.genre AS genre, a.name AS authorName, a.nationality AS nationality " +
            "FROM Book b INNER JOIN b.author a ORDER BY a.name ASC, b.title ASC")
    List<Object[]> findBookAuthorJoin();
}
